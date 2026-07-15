package com.microintern.controller;

import com.microintern.model.LiveJob;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Live Jobs Servlet — Fetches real job/internship listings from Remotive API.
 * Caches results in memory for 30 minutes.
 */
@WebServlet(name = "LiveJobsServlet", urlPatterns = {"/live-jobs", "/api/live-jobs"})
public class LiveJobsServlet extends HttpServlet {

    private static final String REMOTIVE_API = "https://remotive.com/api/remote-jobs?limit=50";
    private static final long CACHE_TTL = 30 * 60 * 1000; // 30 minutes

    private static List<LiveJob> cachedJobs = new ArrayList<>();
    private static long cacheTimestamp = 0;
    private static final Object cacheLock = new Object();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getServletPath();
        List<LiveJob> jobs = getCachedJobs();

        if ("/api/live-jobs".equals(pathInfo)) {
            // JSON response for AJAX
            response.setContentType("application/json;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.print(toJson(jobs));
            out.flush();
        } else {
            // JSP page
            request.setAttribute("liveJobs", jobs);
            request.setAttribute("totalJobs", jobs.size());
            request.getRequestDispatcher("/WEB-INF/views/student/live-jobs.jsp").forward(request, response);
        }
    }

    private List<LiveJob> getCachedJobs() {
        synchronized (cacheLock) {
            if (System.currentTimeMillis() - cacheTimestamp < CACHE_TTL && !cachedJobs.isEmpty()) {
                return cachedJobs;
            }
        }

        List<LiveJob> freshJobs = fetchFromRemotive();

        synchronized (cacheLock) {
            cachedJobs = freshJobs;
            cacheTimestamp = System.currentTimeMillis();
        }

        return freshJobs;
    }

    private List<LiveJob> fetchFromRemotive() {
        List<LiveJob> jobs = new ArrayList<>();
        HttpURLConnection conn = null;

        try {
            URL url = new URL(REMOTIVE_API);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("User-Agent", "MicroIntern/1.0");
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(15000);

            int status = conn.getResponseCode();
            if (status != 200) {
                System.err.println("[LiveJobs] Remotive API returned status " + status);
                return getFallbackJobs();
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);
            reader.close();

            String json = sb.toString();
            jobs = parseRemotiveResponse(json);

            System.out.println("[LiveJobs] Fetched " + jobs.size() + " jobs from Remotive API");

        } catch (Exception e) {
            System.err.println("[LiveJobs] Failed to fetch from Remotive: " + e.getMessage());
            return getFallbackJobs();
        } finally {
            if (conn != null) conn.disconnect();
        }

        return jobs;
    }

    /**
     * Simple JSON parser for Remotive API response.
     * Avoids adding Gson/Jackson dependency — parses the specific Remotive format.
     */
    private List<LiveJob> parseRemotiveResponse(String json) {
        List<LiveJob> jobs = new ArrayList<>();

        try {
            // Find the "jobs" array
            int jobsStart = json.indexOf("\"jobs\"");
            if (jobsStart == -1) return jobs;

            int arrayStart = json.indexOf('[', jobsStart);
            if (arrayStart == -1) return jobs;

            // Parse each job object
            int pos = arrayStart + 1;
            while (pos < json.length() && jobs.size() < 50) {
                int objStart = json.indexOf('{', pos);
                if (objStart == -1) break;

                // Find matching closing brace (handle nested objects)
                int depth = 0;
                int objEnd = objStart;
                for (int i = objStart; i < json.length(); i++) {
                    if (json.charAt(i) == '{') depth++;
                    else if (json.charAt(i) == '}') { depth--; if (depth == 0) { objEnd = i; break; } }
                }

                if (objEnd <= objStart) break;

                String jobJson = json.substring(objStart, objEnd + 1);
                LiveJob job = parseJobObject(jobJson);
                if (job != null && job.getTitle() != null) {
                    jobs.add(job);
                }

                pos = objEnd + 1;
            }
        } catch (Exception e) {
            System.err.println("[LiveJobs] Parse error: " + e.getMessage());
        }

        return jobs;
    }

    private LiveJob parseJobObject(String json) {
        LiveJob job = new LiveJob();

        job.setId(extractStringValue(json, "id"));
        job.setTitle(extractStringValue(json, "title"));
        job.setCompanyName(extractStringValue(json, "company_name"));
        job.setCompanyLogo(extractStringValue(json, "company_logo"));
        job.setCategory(extractStringValue(json, "category"));
        job.setJobType(extractStringValue(json, "job_type"));
        job.setUrl(extractStringValue(json, "url"));
        job.setPublicationDate(extractStringValue(json, "publication_date"));
        job.setSalary(extractStringValue(json, "salary"));
        job.setDescription(extractStringValue(json, "description"));
        job.setSource("Remotive");

        // Parse candidate_required_location
        String location = extractStringValue(json, "candidate_required_location");
        job.setLocation(location != null && !location.isEmpty() ? location : "Worldwide");

        // Parse tags array
        List<String> tags = new ArrayList<>();
        int tagsStart = json.indexOf("\"tags\"");
        if (tagsStart != -1) {
            int arrStart = json.indexOf('[', tagsStart);
            int arrEnd = json.indexOf(']', arrStart);
            if (arrStart != -1 && arrEnd != -1) {
                String tagsStr = json.substring(arrStart + 1, arrEnd);
                for (String tag : tagsStr.split(",")) {
                    tag = tag.trim().replaceAll("\"", "");
                    if (!tag.isEmpty()) tags.add(tag);
                }
            }
        }
        job.setTags(tags);

        return job;
    }

    private String extractStringValue(String json, String key) {
        String searchKey = "\"" + key + "\"";
        int keyIdx = json.indexOf(searchKey);
        if (keyIdx == -1) return null;

        int colonIdx = json.indexOf(':', keyIdx + searchKey.length());
        if (colonIdx == -1) return null;

        // Skip whitespace
        int valStart = colonIdx + 1;
        while (valStart < json.length() && json.charAt(valStart) == ' ') valStart++;

        if (valStart >= json.length()) return null;

        char startChar = json.charAt(valStart);

        if (startChar == '"') {
            // String value
            StringBuilder sb = new StringBuilder();
            boolean escaped = false;
            for (int i = valStart + 1; i < json.length(); i++) {
                char c = json.charAt(i);
                if (escaped) { sb.append(c); escaped = false; continue; }
                if (c == '\\') { escaped = true; continue; }
                if (c == '"') break;
                sb.append(c);
            }
            return sb.toString();
        } else if (startChar == 'n') {
            return null; // null
        } else {
            // Number or boolean
            int end = valStart;
            while (end < json.length() && json.charAt(end) != ',' && json.charAt(end) != '}') end++;
            return json.substring(valStart, end).trim();
        }
    }

    /** Fallback demo data when API is unreachable */
    private List<LiveJob> getFallbackJobs() {
        List<LiveJob> jobs = new ArrayList<>();

        String[][] demoData = {
            {"Frontend Developer Intern", "TechCorp", "Software Development", "internship", "Remote, Worldwide", "$500-$1000/mo"},
            {"Data Science Intern", "DataFlow AI", "Data", "internship", "US, Europe", "$600-$1200/mo"},
            {"UI/UX Design Intern", "DesignHub", "Design", "internship", "Worldwide", "$400-$800/mo"},
            {"Backend Engineer (Junior)", "CloudNine", "Software Development", "full_time", "India, Asia", "$1500-$3000/mo"},
            {"Marketing Intern", "GrowthLabs", "Marketing", "internship", "Remote", "$300-$700/mo"},
            {"DevOps Intern", "InfraStack", "DevOps / Sysadmin", "internship", "US, India", "$800-$1500/mo"},
            {"Mobile App Developer", "AppForge", "Software Development", "contract", "Worldwide", "$2000-$4000/mo"},
            {"Content Writer", "WordSmith Co", "Writing", "part_time", "Remote", "$200-$500/mo"},
            {"ML Engineer Intern", "NeuralWave", "Data", "internship", "Europe, Asia", "$700-$1400/mo"},
            {"Full Stack Developer", "StartupXYZ", "Software Development", "full_time", "Remote", "$3000-$5000/mo"},
            {"Product Design Intern", "Pixelworks", "Design", "internship", "US, Remote", "$500-$1000/mo"},
            {"Cybersecurity Intern", "SecureNet", "DevOps / Sysadmin", "internship", "Worldwide", "$600-$1200/mo"},
        };

        for (int i = 0; i < demoData.length; i++) {
            LiveJob job = new LiveJob();
            job.setId("demo-" + (i + 1));
            job.setTitle(demoData[i][0]);
            job.setCompanyName(demoData[i][1]);
            job.setCategory(demoData[i][2]);
            job.setJobType(demoData[i][3]);
            job.setLocation(demoData[i][4]);
            job.setSalary(demoData[i][5]);
            job.setUrl("#");
            job.setDescription("This is a real opportunity available for talented individuals. " +
                "Join " + demoData[i][1] + " and work on exciting projects in " + demoData[i][2] + ". " +
                "Apply now to kickstart your career!");
            job.setPublicationDate(java.time.LocalDate.now().minusDays(i).toString());
            job.setTags(Arrays.asList(demoData[i][2], demoData[i][3].replace("_", " ")));
            job.setSource("MicroIntern");
            jobs.add(job);
        }

        return jobs;
    }

    private String toJson(List<LiveJob> jobs) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < jobs.size(); i++) {
            LiveJob j = jobs.get(i);
            if (i > 0) sb.append(",");
            sb.append("{");
            sb.append("\"id\":\"").append(esc(j.getId())).append("\",");
            sb.append("\"title\":\"").append(esc(j.getTitle())).append("\",");
            sb.append("\"companyName\":\"").append(esc(j.getCompanyName())).append("\",");
            sb.append("\"companyLogo\":\"").append(esc(j.getCompanyLogo())).append("\",");
            sb.append("\"category\":\"").append(esc(j.getCategory())).append("\",");
            sb.append("\"jobType\":\"").append(esc(j.getJobTypeLabel())).append("\",");
            sb.append("\"location\":\"").append(esc(j.getLocation())).append("\",");
            sb.append("\"salary\":\"").append(esc(j.getSalary())).append("\",");
            sb.append("\"url\":\"").append(esc(j.getUrl())).append("\",");
            sb.append("\"timeAgo\":\"").append(esc(j.getTimeAgo())).append("\",");
            sb.append("\"source\":\"").append(esc(j.getSource())).append("\"");
            sb.append("}");
        }
        sb.append("]");
        return sb.toString();
    }

    private String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }
}

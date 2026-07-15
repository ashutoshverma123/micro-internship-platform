package com.microintern.controller;

import com.microintern.dao.*;
import com.microintern.model.*;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "StudentBookmarksServlet", urlPatterns = {"/student/bookmarks"})
public class StudentBookmarksServlet extends HttpServlet {

    private BookmarkDAO bookmarkDAO;

    @Override
    public void init() throws ServletException {
        bookmarkDAO = new BookmarkDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = SessionUtil.getLoggedInUser(request);
            if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

            int page = 1;
            try { page = Math.max(1, Integer.parseInt(request.getParameter("page"))); } catch (Exception ignored) {}

            List<Task> bookmarkedTasks = bookmarkDAO.findByUserId(user.getId(), page, 12);
            int total = bookmarkDAO.countByUserId(user.getId());

            request.setAttribute("bookmarkedTasks", bookmarkedTasks);
            request.setAttribute("totalBookmarks", total);
            request.setAttribute("currentPage", page);

            String[] flash = SessionUtil.getFlashMessage(request);
            if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

            request.getRequestDispatcher("/WEB-INF/views/student/bookmarks.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/student/dashboard");
        }
    }
}

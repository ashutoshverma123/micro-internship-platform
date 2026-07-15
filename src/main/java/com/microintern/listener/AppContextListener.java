package com.microintern.listener;

import com.microintern.util.DBConnection;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Application lifecycle listener.
 * Initializes the database connection pool on startup
 * and shuts it down on application stop.
 */
@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("========================================");
        System.out.println("  MicroIntern Platform Starting...");
        System.out.println("========================================");

        try {
            // Initialize database connection pool
            DBConnection.initialize();
            System.out.println("[AppContext] Database connection pool initialized");

            // Store app-wide attributes
            sce.getServletContext().setAttribute("appName", "MicroIntern");
            sce.getServletContext().setAttribute("appVersion", "1.0.0");

            System.out.println("========================================");
            System.out.println("  MicroIntern Platform Ready!");
            System.out.println("  URL: http://localhost:8080/micro-internship");
            System.out.println("========================================");

        } catch (Exception e) {
            System.err.println("[AppContext] CRITICAL: Failed to initialize application");
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("[AppContext] Shutting down MicroIntern Platform...");

        // Shutdown database pool
        DBConnection.shutdown();

        System.out.println("[AppContext] MicroIntern Platform stopped.");
    }
}

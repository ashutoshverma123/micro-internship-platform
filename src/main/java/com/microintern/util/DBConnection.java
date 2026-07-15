package com.microintern.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Database connection manager with simple connection pooling.
 * Uses JDBC with MySQL Connector/J.
 *
 * Implements a basic connection pool using BlockingQueue to avoid
 * creating a new connection for every request.
 */
public class DBConnection {

    private static final String PROPERTIES_FILE = "db.properties";
    private static String DB_URL;
    private static String DB_USER;
    private static String DB_PASSWORD;
    private static int POOL_SIZE;
    private static BlockingQueue<Connection> connectionPool;
    private static boolean initialized = false;

    // Private constructor — singleton utility
    private DBConnection() {}

    /**
     * Initialize the connection pool. Called once on application startup.
     */
    public static synchronized void initialize() {
        if (initialized) return;

        try {
            Properties props = new Properties();
            InputStream is = DBConnection.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE);

            if (is == null) {
                System.err.println("[DBConnection] WARNING: Cannot find " + PROPERTIES_FILE + " — using defaults");
                DB_URL = "jdbc:mysql://localhost:3306/micro_internship_db?useSSL=false&serverTimezone=Asia/Kolkata&allowPublicKeyRetrieval=true";
                DB_USER = "root";
                DB_PASSWORD = "root";
                POOL_SIZE = 10;
            } else {
                props.load(is);
                is.close();
                DB_URL = props.getProperty("db.url");
                DB_USER = props.getProperty("db.username", "root");
                DB_PASSWORD = props.getProperty("db.password", "");
                POOL_SIZE = Integer.parseInt(props.getProperty("db.pool.maxSize", "10"));
            }

            String driver = "com.mysql.cj.jdbc.Driver";
            Class.forName(driver);

            // Initialize connection pool — graceful if DB is down
            connectionPool = new ArrayBlockingQueue<>(POOL_SIZE);
            try {
                for (int i = 0; i < Math.min(POOL_SIZE, 3); i++) {
                    connectionPool.offer(createConnection());
                }
                System.out.println("[DBConnection] Pool initialized with " + connectionPool.size() + " connections");
            } catch (Exception dbEx) {
                System.err.println("[DBConnection] WARNING: MySQL not available — connections will be created on demand");
                System.err.println("[DBConnection] Ensure MySQL is running and database 'micro_internship_db' exists");
            }

            initialized = true;

        } catch (Exception e) {
            System.err.println("[DBConnection] WARNING: " + e.getMessage());
            // Don't throw — let the app start; DB errors will surface on first query
            connectionPool = new ArrayBlockingQueue<>(10);
            POOL_SIZE = 10;
            initialized = true;
        }
    }

    /**
     * Get a connection from the pool.
     */
    public static Connection getConnection() throws SQLException {
        if (!initialized) {
            initialize();
        }

        try {
            Connection conn = connectionPool.poll();

            if (conn == null || conn.isClosed() || !conn.isValid(2)) {
                // Create a new connection if pool is exhausted or connection is stale
                conn = createConnection();
            }

            return conn;

        } catch (Exception e) {
            throw new SQLException("Failed to get connection from pool", e);
        }
    }

    /**
     * Return a connection to the pool.
     */
    public static void returnConnection(Connection conn) {
        if (conn != null) {
            try {
                if (!conn.isClosed() && conn.isValid(2)) {
                    // Reset auto-commit in case it was changed
                    if (!conn.getAutoCommit()) {
                        conn.setAutoCommit(true);
                    }
                    connectionPool.offer(conn);
                } else {
                    // Connection is stale, create a new one
                    connectionPool.offer(createConnection());
                }
            } catch (SQLException e) {
                try {
                    connectionPool.offer(createConnection());
                } catch (SQLException ex) {
                    System.err.println("[DBConnection] Failed to replace stale connection: " + ex.getMessage());
                }
            }
        }
    }

    /**
     * Close a connection (use in finally blocks when not returning to pool).
     */
    public static void closeConnection(Connection conn) {
        returnConnection(conn);
    }

    /**
     * Create a raw JDBC connection.
     */
    private static Connection createConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /**
     * Shutdown the pool — call on application shutdown.
     */
    public static synchronized void shutdown() {
        if (connectionPool != null) {
            for (Connection conn : connectionPool) {
                try {
                    if (conn != null && !conn.isClosed()) {
                        conn.close();
                    }
                } catch (SQLException e) {
                    System.err.println("[DBConnection] Error closing connection: " + e.getMessage());
                }
            }
            connectionPool.clear();
            initialized = false;
            System.out.println("[DBConnection] Pool shutdown complete");
        }
    }

    /**
     * Get pool status info (for admin monitoring).
     */
    public static String getPoolStatus() {
        if (connectionPool == null) return "Not initialized";
        return String.format("Pool: %d available / %d total", connectionPool.size(), POOL_SIZE);
    }
}

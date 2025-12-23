package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {

    private static final String USERNAME = "pom";
    private static final String PASSWORD = "qwer";
    private static final String URL = "jdbc:postgresql://localhost:5777/postgres";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}

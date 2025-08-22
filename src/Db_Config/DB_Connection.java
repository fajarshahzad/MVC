package Db_Config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB_Connection {
    private static final String URL = "jdbc:postgresql://localhost:5432/fajar";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

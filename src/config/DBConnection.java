package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bus_system",
                "root",
                "Irfan@2003" // change this
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
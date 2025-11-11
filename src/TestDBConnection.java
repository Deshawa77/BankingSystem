package model;

public class TestDBConnection {
    public static void main(String[] args) {
        java.sql.Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("Database connection test successful!");
        } else {
            System.out.println("Database connection failed!");
        }
    }
}

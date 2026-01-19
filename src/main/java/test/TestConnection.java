package test;

import java.sql.Connection;
import java.sql.SQLException;
import util.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        System.out.println("=== DATABASE CONNECTION UNIT TESTS STARTED ===\n");

        testDatabaseConnection();

        System.out.println("\n=== DATABASE CONNECTION UNIT TESTS COMPLETED ===");
    }

    private static void testDatabaseConnection() {

        System.out.println("Test Case 1: Database Connection");

        String expected = "Connection successful";
        String actual;

        try (Connection conn = DBConnection.getConnection()) {
            actual = "Connection successful";
        } catch (SQLException e) {
            actual = "Connection failed";
        }

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }
}

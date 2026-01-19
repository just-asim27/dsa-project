package test;

import service.UserService;

public class TestDeleteProfile {

    private static UserService userService = new UserService();

    public static void main(String[] args) {

        System.out.println("=== DELETE PROFILE UNIT TESTS STARTED ===\n");

        testDeleteWithCorrectPassword();
        testDeleteWithWrongPassword();

        System.out.println("\n=== DELETE PROFILE UNIT TESTS COMPLETED ===");
    }

    private static void testDeleteWithCorrectPassword() {

        System.out.println("Test Case 1: Delete Profile with Correct Password");

        userService.signup("TestUser", "delete_profile_101", "pass123", "pass123");

        String expected = "Profile deleted successfully";
        String actual = userService.deleteProfile("delete_profile_101", "pass123");

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }

    private static void testDeleteWithWrongPassword() {

        System.out.println("Test Case 2: Delete Profile with Wrong Password");

        userService.signup("Ali", "delete_profile_102", "mypassword", "mypassword");

        String expected = "Password incorrect";
        String actual = userService.deleteProfile("delete_profile_102", "wrongpass");

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }
}

package test;

import service.UserService;

public class TestSignup {

    private static UserService userService = new UserService();

    public static void main(String[] args) {

        System.out.println("=== SIGNUP UNIT TESTS STARTED ===\n");

        testSuccessfulSignup();
        testDuplicateUsername();
        testPasswordMismatch();

        System.out.println("\n=== SIGNUP UNIT TESTS COMPLETED ===");
    }

    private static void testSuccessfulSignup() {

        System.out.println("Test Case 1: Successful Signup");

        String expected = "Signup successful";
        String actual = userService.signup(
                "Asim",
                "asim_unique_130",   
                "12345",
                "12345"
        );

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }

    private static void testDuplicateUsername() {

        System.out.println("Test Case 2: Duplicate Username");

        userService.signup(
                "Ali",
                "duplicate_user_2",
                "abc123",
                "abc123"
        );

        String expected = "Username already exists";
        String actual = userService.signup(
                "Ahmed",
                "duplicate_user_1",
                "xyz123",
                "xyz123"
        );

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }

    private static void testPasswordMismatch() {

        System.out.println("Test Case 3: Password Mismatch");

        String expected = "Password and confirm password do not match";
        String actual = userService.signup(
                "Sara",
                "sara_unique_202",   
                "11111",
                "22222"
        );

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }
}
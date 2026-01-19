package test;

import model.User;
import service.UserService;

public class TestLogin {

    private static UserService userService = new UserService();

    public static void main(String[] args) {

        System.out.println("=== LOGIN UNIT TESTS STARTED ===\n");

        testSuccessfulLogin();
        testWrongPassword();
        testUserDoesNotExist();

        System.out.println("\n=== LOGIN UNIT TESTS COMPLETED ===");
    }

    private static void testSuccessfulLogin() {

        System.out.println("Test Case 1: Successful Login");

        userService.signup(
                "Asim",
                "login_user_101",
                "pass123",
                "pass123"
        );

        User user = userService.login("login_user_101", "pass123");

        String expected = "User logged in";
        String actual = (user != null) ? "User logged in" : "Login failed";

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);

        if (user != null) {
            System.out.println("Name: " + user.getName());
            System.out.println("Revenue : " + user.getRevenue());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testWrongPassword() {

        System.out.println("Test Case 2: Wrong Password");

        userService.signup(
                "Ali",
                "login_user_102",
                "correct123",
                "correct123"
        );

        User user = userService.login("login_user_102", "wrong123");

        String expected = "Login failed";
        String actual = (user == null) ? "Login failed" : "User logged in";

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }

    private static void testUserDoesNotExist() {

        System.out.println("Test Case 3: User Does Not Exist");

        User user = userService.login("ghost_user_999", "no_pass");

        String expected = "Login failed";
        String actual = (user == null) ? "Login failed" : "User logged in";

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }
}
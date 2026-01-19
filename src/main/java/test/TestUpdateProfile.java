package test;

import service.UserService;

public class TestUpdateProfile {

    private static UserService userService = new UserService();

    public static void main(String[] args) {

        System.out.println("=== UPDATE PROFILE UNIT TESTS STARTED ===\n");

        testSuccessfulUpdate();
        testPasswordMismatch();

        System.out.println("\n=== UPDATE PROFILE UNIT TESTS COMPLETED ===");
    }

    private static void testSuccessfulUpdate() {

        System.out.println("Test Case 1: Successful Profile Update");

        userService.signup("OriginalName", "update_user_101", "pass123", "pass123");

        String expected = "Profile updated successfully";
        String actual = userService.updateProfile(
                "update_user_101",  
                "NewName",         
                "newpass123",      
                "newpass123"       
        );

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }

    private static void testPasswordMismatch() {

        System.out.println("Test Case 2: Password Mismatch");

        userService.signup("Ali", "update_user_102", "mypassword", "mypassword");

        String expected = "Password and confirm password do not match";
        String actual = userService.updateProfile(
                "update_user_102",  
                "AliNew",            
                "pass123",           
                "wrong123"          
        );

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("---------------------------------\n");
    }
}

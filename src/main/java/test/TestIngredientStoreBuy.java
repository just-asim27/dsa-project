package test;

import service.IngredientService;
import model.User;
import service.UserService;

public class TestIngredientStoreBuy {

    private static IngredientService ingredientService = new IngredientService();
    private static UserService userService = new UserService();
    private static User testUser;

    public static void main(String[] args) {

        System.out.println("=== INGREDIENT STORE BUY UNIT TESTS STARTED ===\n");
        
        userService.signup("Asim", "ingredient_user_30", "pass123", "pass123");
        testUser = userService.login("ingredient_user_30", "pass123");

        testBuyWithSufficientFunds();
        testBuyWithInsufficientFunds();
        testBuySameIngredientMultipleTimes();

        System.out.println("\n=== INGREDIENT STORE BUY UNIT TESTS COMPLETED ===");
    }

    private static void testBuyWithSufficientFunds() {
        System.out.println("Test Case 1: Buy Ingredient with Sufficient Funds");

        int ingredientId = 9;
        int quantity = 1;
        String expected = "Bought successfully";

        String actual = ingredientService.buyIngredient(testUser, ingredientId, quantity);

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("User Remaining Revenue: $" + testUser.getRevenue());
        System.out.println("---------------------------------\n");
    }

    private static void testBuyWithInsufficientFunds() {
        System.out.println("Test Case 2: Buy Ingredient with Insufficient Funds");

        int ingredientId = 9;
        int quantity = 1000;  
        String expected = "Not enough money";

        String actual = ingredientService.buyIngredient(testUser, ingredientId, quantity);
        testUser = userService.login(testUser.getUsername(), testUser.getPassword());

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("User Remaining Revenue: $" + testUser.getRevenue());
        System.out.println("---------------------------------\n");
    }

    private static void testBuySameIngredientMultipleTimes() {
        System.out.println("Test Case 3: Buy Same Ingredient Multiple Times");

        int ingredientId = 9;
        int firstQuantity = 1;
        int secondQuantity = 10;

        ingredientService.buyIngredient(testUser, ingredientId, firstQuantity);

        String actual = ingredientService.buyIngredient(testUser, ingredientId, secondQuantity);
        String expected = "Bought successfully";

        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println("Check Inventory Quantity Updated Correctly");
        System.out.println("User Remaining Revenue: $" + testUser.getRevenue());
        System.out.println("---------------------------------\n");
    }
}

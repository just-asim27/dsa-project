package test;

import service.IngredientService;
import model.Ingredient;

import java.util.ArrayList;

public class TestIngredientStoreView {

    private static IngredientService ingredientService = new IngredientService();

    public static void main(String[] args) {

        System.out.println("=== INGREDIENT STORE VIEW & SORT UNIT TESTS STARTED ===\n");

        testViewAllIngredients();
        testSortIngredientsByPriceAscending();
        testSortIngredientsByPriceDescending();

        System.out.println("\n=== INGREDIENT STORE VIEW & SORT UNIT TESTS COMPLETED ===");
    }

    private static void testViewAllIngredients() {
        System.out.println("Test Case 1: View All Ingredients");

        ArrayList<Ingredient> list = ingredientService.getAllIngredients();

        System.out.println("Expected: List of all ingredients (read-only)");
        System.out.println("Actual  :");
        for (Ingredient ing : list) {
            System.out.println(" - " + ing.getName() + " | " + ing.getUnit() + " | $" + ing.getUnitPrice());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testSortIngredientsByPriceAscending() {
        System.out.println("Test Case 2: Sort Ingredients by Price (Ascending)");
        
        ArrayList<Ingredient> sortedList = ingredientService.getAllIngredientsSortedByPrice(true);

        System.out.println("Expected: List sorted from lowest to highest price");
        System.out.println("Actual  :");
        for (Ingredient ing : sortedList) {
            System.out.println(" - " + ing.getName() + " | $" + ing.getUnitPrice());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testSortIngredientsByPriceDescending() {
        System.out.println("Test Case 3: Sort Ingredients by Price (Descending)");
        
        ArrayList<Ingredient> sortedList = ingredientService.getAllIngredientsSortedByPrice(false);

        System.out.println("Expected: List sorted from highest to lowest price");
        System.out.println("Actual  :");
        for (Ingredient ing : sortedList) {
            System.out.println(" - " + ing.getName() + " | $" + ing.getUnitPrice());
        }

        System.out.println("---------------------------------\n");
    }
}

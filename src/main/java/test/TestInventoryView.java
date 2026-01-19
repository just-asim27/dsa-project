package test;

import service.InventoryService;
import service.IngredientService;
import service.UserService;

import model.InventoryIngredient;
import model.User;

import java.util.ArrayList;

public class TestInventoryView {

    private static InventoryService inventoryService = new InventoryService();
    private static IngredientService ingredientService = new IngredientService();
    private static UserService userService = new UserService();

    private static User testUser;

    public static void main(String[] args) {

        System.out.println("=== INVENTORY VIEW & SORT UNIT TESTS STARTED ===\n");

        setupTestUserAndInventory();

        testViewUserInventory();
        testSortByQuantityAscending();
        testSortByQuantityDescending();
        testSortByTotalValueAscending();
        testSortByTotalValueDescending();
        testCalculateTotalInventoryValue();
        testViewEmptyInventory();

        System.out.println("\n=== INVENTORY VIEW & SORT UNIT TESTS COMPLETED ===");
    }

    private static void setupTestUserAndInventory() {

        System.out.println("Setting up test user and inventory...\n");

        userService.signup("Asim", "inventory_user_44", "pass123", "pass123");
        testUser = userService.login("inventory_user_44", "pass123");

        ingredientService.buyIngredient(testUser, 1, 1);
        ingredientService.buyIngredient(testUser, 2, 2);
        ingredientService.buyIngredient(testUser, 4, 4);
    }

    private static void testViewUserInventory() {

        System.out.println("Test Case 1: View User Inventory");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(testUser.getUserId());

        System.out.println("Expected: List of purchased ingredients");
        System.out.println("Actual  :");

        for (InventoryIngredient ing : list) {
            System.out.println(
                " - " + ing.getName() +
                " | Qty: " + ing.getQuantity() +
                " | Unit Price: $" + ing.getUnitPrice() +
                " | Total: $" + ing.getTotalValue()
            );
        }

        System.out.println("---------------------------------\n");
    }

    private static void testSortByQuantityAscending() {

        System.out.println("Test Case 2: Sort Inventory by Quantity (Ascending)");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(testUser.getUserId());

        ArrayList<InventoryIngredient> sorted =
                inventoryService.sortByQuantity(list, true);

        System.out.println("Expected: Inventory sorted from lowest to highest quantity");
        System.out.println("Actual  :");

        for (InventoryIngredient ing : sorted) {
            System.out.println(" - " + ing.getName() + " | Qty: " + ing.getQuantity());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testSortByQuantityDescending() {

        System.out.println("Test Case 3: Sort Inventory by Quantity (Descending)");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(testUser.getUserId());

        ArrayList<InventoryIngredient> sorted =
                inventoryService.sortByQuantity(list, false);

        System.out.println("Expected: Inventory sorted from highest to lowest quantity");
        System.out.println("Actual  :");

        for (InventoryIngredient ing : sorted) {
            System.out.println(" - " + ing.getName() + " | Qty: " + ing.getQuantity());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testSortByTotalValueAscending() {

        System.out.println("Test Case 4: Sort Inventory by Total Value (Ascending)");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(testUser.getUserId());

        ArrayList<InventoryIngredient> sorted =
                inventoryService.sortByTotalValue(list, true);

        System.out.println("Expected: Inventory sorted from lowest to highest total value");
        System.out.println("Actual  :");

        for (InventoryIngredient ing : sorted) {
            System.out.println(" - " + ing.getName() + " | Total: $" + ing.getTotalValue());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testSortByTotalValueDescending() {

        System.out.println("Test Case 5: Sort Inventory by Total Value (Descending)");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(testUser.getUserId());

        ArrayList<InventoryIngredient> sorted =
                inventoryService.sortByTotalValue(list, false);

        System.out.println("Expected: Inventory sorted from highest to lowest total value");
        System.out.println("Actual  :");

        for (InventoryIngredient ing : sorted) {
            System.out.println(" - " + ing.getName() + " | Total: $" + ing.getTotalValue());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testCalculateTotalInventoryValue() {

        System.out.println("Test Case 6: Calculate Total Inventory Value");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(testUser.getUserId());

        double total = inventoryService.calculateTotalInventoryValue(list);

        System.out.println("Expected: Sum of all inventory item total values");
        System.out.println("Actual  : $" + total);

        System.out.println("---------------------------------\n");
    }
    
    private static void testViewEmptyInventory() {

        System.out.println("Test Case 7: View Inventory When No Ingredients Purchased");

        userService.signup("Ali", "empty_inventory_user_1", "pass123", "pass123");
        User emptyUser = userService.login("empty_inventory_user_1", "pass123");

        ArrayList<InventoryIngredient> list =
                inventoryService.getUserInventory(emptyUser.getUserId());

        System.out.println("Expected: Empty inventory list");
        System.out.println("Actual  :");

        if (list.isEmpty()) {
            System.out.println(" - Inventory is empty (no ingredients purchased yet)");
        } else {
            for (InventoryIngredient ing : list) {
                System.out.println(
                    " - " + ing.getName() +
                    " | Qty: " + ing.getQuantity()
                );
            }
        }

        System.out.println("---------------------------------\n");
    }

}

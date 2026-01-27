package test;

import service.BakeryItemService;
import model.BakeryItem;

import java.util.ArrayList;

public class TestProductionAreaView {

    private static BakeryItemService bakeryItemService = new BakeryItemService();

    public static void main(String[] args) {

        System.out.println("=== PRODUCTION AREA VIEW UNIT TESTS STARTED ===\n");

        testViewAllBakeryItems();
        testFilterBakeryItemsByCategory("Cake");

        System.out.println("\n=== PRODUCTION AREA VIEW UNIT TESTS COMPLETED ===");
    }

    private static void testViewAllBakeryItems() {
        System.out.println("Test Case 1: View All Bakery Items");

        ArrayList<BakeryItem> list = bakeryItemService.getAllBakeryItems();

        System.out.println("Expected: List of all bakery items (read-only)");
        System.out.println("Actual  :");
        for (BakeryItem item : list) {
            System.out.println(" - " + item.getName() + " | " + item.getDescription() + " | " + item.getCategory());
        }

        System.out.println("---------------------------------\n");
    }

    private static void testFilterBakeryItemsByCategory(String category) {
        System.out.println("Test Case 2: Filter Bakery Items by Category: " + category);
        ArrayList<BakeryItem> filteredList = bakeryItemService.filterByCategory(category);

        System.out.println("Expected: Only bakery items with category = " + category);
        System.out.println("Actual  :");
        for (BakeryItem item : filteredList) {
            System.out.println(" - " + item.getName() + " | " + item.getDescription() + " | " + item.getCategory());
        }

        System.out.println("---------------------------------\n");
    }
}
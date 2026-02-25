package service;

import dao.BakeryItemDAO;
import model.BakeryItem;
import java.util.Collections;
import java.util.Comparator;
import model.BakingJob;
import model.User;
import model.InventoryIngredient;
import model.RecipeIngredient;
import java.util.ArrayList;

public class BakeryItemService {

    private BakeryItemDAO bakeryItemDAO;
    private ArrayList<BakeryItem> bakeryItems;
    private BakeryItemQueueService bakeryItemQueueService;

    public BakeryItemService() {
        bakeryItemDAO = new BakeryItemDAO();
        bakeryItems = bakeryItemDAO.getAllBakeryItems(); 
        bakeryItemQueueService = new BakeryItemQueueService();
    }

    public ArrayList<BakeryItem> getAllBakeryItems() {
        return new ArrayList<>(bakeryItems);
    }

    public ArrayList<BakeryItem> filterByCategory(String category) {
        ArrayList<BakeryItem> filteredItems = new ArrayList<>();
        for (BakeryItem item : bakeryItems) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                filteredItems.add(item);
            }
        }
        return filteredItems;
    }
    
    public ArrayList<BakeryItem> sortByBakingTime(boolean ascending) {
        ArrayList<BakeryItem> sortedList = new ArrayList<>(bakeryItems);

        Collections.sort(sortedList, new Comparator<BakeryItem>() {
            @Override
            public int compare(BakeryItem b1, BakeryItem b2) {
                return ascending ?
                        Integer.compare(b1.getBakingTime(), b2.getBakingTime()) :
                        Integer.compare(b2.getBakingTime(), b1.getBakingTime());
            }
        });

        return sortedList;
    }

    public ArrayList<BakeryItem> sortBySellingPrice(boolean ascending) {
        ArrayList<BakeryItem> sortedList = new ArrayList<>(bakeryItems);

        Collections.sort(sortedList, new Comparator<BakeryItem>() {
            @Override
            public int compare(BakeryItem b1, BakeryItem b2) {
                return ascending ?
                        Double.compare(b1.getSellingPrice(), b2.getSellingPrice()) :
                        Double.compare(b2.getSellingPrice(), b1.getSellingPrice());
            }
        });

        return sortedList;
    }
    
    public String bakeBakeryItem(User user, BakeryItem bakeryItem) {
       
        InventoryService inventoryService = new InventoryService(user.getUserId());
        RecipeIngredientService recipeService = new RecipeIngredientService();

        
        ArrayList<InventoryIngredient> userInventory = inventoryService.getUserInventory();
        ArrayList<RecipeIngredient> recipeIngredients = recipeService.getRecipeIngredients(bakeryItem.getBakeryItemId());

       
        for (RecipeIngredient ri : recipeIngredients) {
            boolean found = false;
            for (InventoryIngredient inv : userInventory) {
                if (inv.getIngredientId() == ri.getIngredientId() && inv.getQuantity() >= ri.getRequiredQuantity()) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return "Insufficient ingredients for " + bakeryItem.getName();
            }
        }

        
        ArrayList<InventoryIngredient> ingredientsToDeduct = new ArrayList<>();
        for (RecipeIngredient ri : recipeIngredients) {
            ingredientsToDeduct.add(new InventoryIngredient(
                ri.getIngredientId(),
                ri.getName(),
                ri.getUnit(),
                ri.getUnitPrice(),
                ri.getRequiredQuantity()
            ));
        }
        
        inventoryService.deductIngredients(ingredientsToDeduct);

        int userId = user.getUserId();

        BakingJob job = new BakingJob(
            bakeryItem.getBakeryItemId(),
            bakeryItem.getName(),
            bakeryItem.getBakingTime(),
            bakeryItem.getSellingPrice()
        );

        bakeryItemQueueService.enqueueBakingJob(userId, job);

        return "success";
        
    }

}

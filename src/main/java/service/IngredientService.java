package service;

import dao.IngredientDAO;
import dao.InventoryDAO;
import dao.UserDAO;
import model.Ingredient;
import model.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class IngredientService {

    private IngredientDAO ingredientDAO;
    private InventoryDAO inventoryDAO;
    private UserDAO userDAO;
    private ArrayList<Ingredient> ingredientList;

    public IngredientService() {
        ingredientDAO = new IngredientDAO();
        inventoryDAO = new InventoryDAO();
        userDAO = new UserDAO();
        ingredientList = ingredientDAO.getAllIngredients();
    }

    public ArrayList<Ingredient> getAllIngredients() {
        return new ArrayList<>(ingredientList);
    }

    public ArrayList<Ingredient> getAllIngredientsSortedByPrice(boolean ascending) {
        ArrayList<Ingredient> sortedList = new ArrayList<>(ingredientList);

        Collections.sort(sortedList, new Comparator<Ingredient>() {
            @Override
            public int compare(Ingredient i1, Ingredient i2) {
                return ascending ?
                        Double.compare(i1.getUnitPrice(), i2.getUnitPrice()) :
                        Double.compare(i2.getUnitPrice(), i1.getUnitPrice());
            }
        });

        return sortedList;
    }

    public String buyIngredient(User user, int ingredientId, int quantity) {
        Ingredient ingredient = null;
        for (Ingredient ing : ingredientList) {
            if (ing.getIngredientId() == ingredientId) {
                ingredient = ing;
                break;
            }
        }

        double totalCost = ingredient.getUnitPrice() * quantity;
        if (user.getRevenue() < totalCost) return "Not enough money";

        int inventoryId = inventoryDAO.getInventoryIdByUser(user.getUserId());
        if (inventoryId == -1) {
            inventoryId = inventoryDAO.createInventory(user.getUserId());
        }

        int existingQuantity = inventoryDAO.getIngredientQuantity(inventoryId, ingredientId);
        if (existingQuantity != -1) {
            inventoryDAO.updateIngredientQuantity(inventoryId, ingredientId, existingQuantity + quantity);
        } else {
            inventoryDAO.addIngredientToInventory(inventoryId, ingredientId, quantity);
        }

        userDAO.updateRevenue(user.getUserId(), user.getRevenue() - totalCost);
        user.setRevenue(user.getRevenue() - totalCost);

        return "Bought successfully";
    }

}

package service;

import dao.InventoryDAO;
import model.InventoryIngredient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class InventoryService {

    private InventoryDAO inventoryDAO;
    private ArrayList<InventoryIngredient> inventoryList; 
    private int inventoryId;

    public InventoryService(int userId) {
        this.inventoryDAO = new InventoryDAO();
        this.inventoryList = inventoryDAO.getInventoryByUserId(userId); 
        this.inventoryId = inventoryDAO.getInventoryIdByUser(userId);

        for (InventoryIngredient ingredient : inventoryList) {
            double totalValue = ingredient.getUnitPrice() * ingredient.getQuantity();
            ingredient.setTotalValue(totalValue);
        }
    }

    public ArrayList<InventoryIngredient> getUserInventory() {
        return new ArrayList<>(inventoryList);
    }

    public double calculateTotalInventoryValue() {
        double total = 0;
        for (InventoryIngredient ingredient : inventoryList) {
            total += ingredient.getTotalValue();
        }
        return total;
    }

    public ArrayList<InventoryIngredient> sortByQuantity(boolean ascending) {
        ArrayList<InventoryIngredient> sortedList = new ArrayList<>(inventoryList);

        Collections.sort(sortedList, new Comparator<InventoryIngredient>() {
            @Override
            public int compare(InventoryIngredient i1, InventoryIngredient i2) {
                return ascending ?
                        Integer.compare(i1.getQuantity(), i2.getQuantity()) :
                        Integer.compare(i2.getQuantity(), i1.getQuantity());
            }
        });

        return sortedList;
    }

    public ArrayList<InventoryIngredient> sortByTotalValue(boolean ascending) {
        ArrayList<InventoryIngredient> sortedList = new ArrayList<>(inventoryList);

        Collections.sort(sortedList, new Comparator<InventoryIngredient>() {
            @Override
            public int compare(InventoryIngredient i1, InventoryIngredient i2) {
                return ascending ?
                        Double.compare(i1.getTotalValue(), i2.getTotalValue()) :
                        Double.compare(i2.getTotalValue(), i1.getTotalValue());
            }
        });

        return sortedList;
    }
    
    public void deductIngredients(ArrayList<InventoryIngredient> ingredientsToDeduct) {
        for (InventoryIngredient required : ingredientsToDeduct) {
            for (InventoryIngredient actual : inventoryList) {
                if (actual.getIngredientId() == required.getIngredientId()) {
                    int newQty = actual.getQuantity() - required.getQuantity();
                    actual.setQuantity(newQty);
                    actual.setTotalValue(newQty * actual.getUnitPrice());

                    inventoryDAO.updateIngredientQuantity(
                        inventoryId, 
                        actual.getIngredientId(), 
                        newQty
                    );
                    break;
                }
            }
        }
    }

}

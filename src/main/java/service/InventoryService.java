package service;

import dao.InventoryDAO;
import model.InventoryIngredient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class InventoryService {

    private InventoryDAO inventoryDAO;

    public InventoryService() {
        this.inventoryDAO = new InventoryDAO();
    }

    public ArrayList<InventoryIngredient> getUserInventory(int userId) {
        ArrayList<InventoryIngredient> inventoryList = inventoryDAO.getInventoryByUserId(userId);

        for (InventoryIngredient ingredient : inventoryList) {
            double totalValue = ingredient.getUnitPrice() * ingredient.getQuantity();
            ingredient.setTotalValue(totalValue);
        }

        return inventoryList;
    }

    public double calculateTotalInventoryValue(ArrayList<InventoryIngredient> inventoryList) {
        double total = 0;
        for (InventoryIngredient ingredient : inventoryList) {
            total += ingredient.getTotalValue();
        }
        return total;
    }

    public ArrayList<InventoryIngredient> sortByQuantity(ArrayList<InventoryIngredient> inventoryList, boolean ascending) {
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

    public ArrayList<InventoryIngredient> sortByTotalValue(ArrayList<InventoryIngredient> inventoryList, boolean ascending) {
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
}

package service;

import dao.BakeryItemDAO;
import model.BakeryItem;

import java.util.ArrayList;

public class BakeryItemService {

    private BakeryItemDAO bakeryItemDAO;
    private ArrayList<BakeryItem> bakeryItems; 

    public BakeryItemService() {
        bakeryItemDAO = new BakeryItemDAO();
        bakeryItems = bakeryItemDAO.getAllBakeryItems(); 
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
}

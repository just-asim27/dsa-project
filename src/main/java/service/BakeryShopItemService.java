package service;

import dao.BakeryShopItemDAO;
import model.BakeryShopItem;
import model.BakingJob;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class BakeryShopItemService {

    private BakeryShopItemDAO bakeryShopItemDAO;
    private ArrayList<BakeryShopItem> shopItems;

    public BakeryShopItemService(int userId) {
        this.bakeryShopItemDAO = new BakeryShopItemDAO();
        this.shopItems = bakeryShopItemDAO.getUserBakeryItems(userId);

        for (BakeryShopItem item : shopItems) {
            item.setQuantity(item.getQuantity()); 
        }
    }

    public ArrayList<BakeryShopItem> getUserBakeryItems() {
        return new ArrayList<>(shopItems);
    }

    public double calculateTotalShopValue() {
        double total = 0;
        for (BakeryShopItem item : shopItems) {
            total += item.getTotalValue();
        }
        return total;
    }

    public ArrayList<BakeryShopItem> sortByQuantity(boolean ascending) {
        ArrayList<BakeryShopItem> sortedList = new ArrayList<>(shopItems);
        Collections.sort(sortedList, new Comparator<BakeryShopItem>() {
            @Override
            public int compare(BakeryShopItem i1, BakeryShopItem i2) {
                return ascending ?
                        Integer.compare(i1.getQuantity(), i2.getQuantity()) :
                        Integer.compare(i2.getQuantity(), i1.getQuantity());
            }
        });
        return sortedList;
    }

    public ArrayList<BakeryShopItem> sortByTotalValue(boolean ascending) {
        ArrayList<BakeryShopItem> sortedList = new ArrayList<>(shopItems);
        Collections.sort(sortedList, new Comparator<BakeryShopItem>() {
            @Override
            public int compare(BakeryShopItem i1, BakeryShopItem i2) {
                return ascending ?
                        Double.compare(i1.getTotalValue(), i2.getTotalValue()) :
                        Double.compare(i2.getTotalValue(), i1.getTotalValue());
            }
        });
        return sortedList;
    }
    
    private BakeryShopItem findByBakeryItemId(int bakeryItemId) {
        for (BakeryShopItem item : shopItems) {
            if (item.getBakeryItemId() == bakeryItemId) {
                return item;
            }
        }
        return null;
    }


    public void addSingleBakedItem(int userId, BakingJob completedJob) {
    	
    		int bakeryItemId = completedJob.getBakeryItemId();

        BakeryShopItem existingItem = findByBakeryItemId(bakeryItemId);

        if (existingItem != null) {
            bakeryShopItemDAO.updateQuantity(
                userId,
                bakeryItemId,
                existingItem.getQuantity() + 1
            );
        } else {
            BakeryShopItem newItem = new BakeryShopItem(
                bakeryItemId,
                completedJob.getBakeryItemName(),
                completedJob.getSellingPrice(),
                1
            );
            bakeryShopItemDAO.insertShopItem(userId, newItem);
        }
    }
    
    public boolean serveSingleItem(int userId, int bakeryItemId) {
        BakeryShopItem item = findByBakeryItemId(bakeryItemId);

        if (item == null || item.getQuantity() <= 0) {
            return false;
        }

        item.setQuantity(item.getQuantity() - 1);
        bakeryShopItemDAO.updateQuantity(userId, bakeryItemId, item.getQuantity());
        return true;
    }
  
}

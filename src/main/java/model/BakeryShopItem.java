package model;

public class BakeryShopItem {

    private int bakeryItemId;
    private String name;
    private double sellingPrice;
    private int quantity;
    private double totalValue;

    public BakeryShopItem(int bakeryItemId, String name, double sellingPrice, int quantity) {
        this.bakeryItemId = bakeryItemId;
        this.name = name;
        this.sellingPrice = sellingPrice;
        this.quantity = quantity;
        this.totalValue = sellingPrice * quantity;
    }

    public int getBakeryItemId() {
        return bakeryItemId;
    }

    public String getName() {
        return name;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        recalcTotalValue();
    }

    public double getTotalValue() {
        return totalValue;
    }

    private void recalcTotalValue() {
        this.totalValue = this.quantity * this.sellingPrice;
    }

}

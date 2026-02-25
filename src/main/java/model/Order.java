package model;

public class Order {

    private static int counter = 1;

    private int orderId;
    private int bakeryItemId;
    private String bakeryItemName;
    private double sellingPrice;
    private int totalTimeLimit;
    private long startTime;

    public Order(int bakeryItemId, String bakeryItemName, int totalTimeLimit, double sellingPrice) {
        this.orderId = counter++;
        this.bakeryItemId = bakeryItemId;
        this.bakeryItemName = bakeryItemName;
        this.totalTimeLimit = totalTimeLimit;
        this.startTime = -1;
        this.sellingPrice = sellingPrice;
    }

    public int getOrderId() { return orderId; }
    public int getBakeryItemId() { return bakeryItemId; }
    public String getBakeryItemName() { return bakeryItemName; }
    public int getTotalTimeLimit() { return totalTimeLimit; }
    public long getStartTime() { return startTime; }
    public double getSellingPrice() { return sellingPrice; }
    
    public void setStartTime(long startTime) { this.startTime = startTime; }
}

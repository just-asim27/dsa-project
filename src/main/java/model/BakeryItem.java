package model;

public class BakeryItem {

    private int bakeryItemId;
    private String name;
    private String description;
    private String category;
    private int bakingTime;
    private double sellingPrice;

    public BakeryItem(int bakeryItemId, String name, String description, String category, int bakingTime, double sellingPrice) {
        this.bakeryItemId = bakeryItemId;
        this.name = name;
        this.description = description;
        this.category = category;
        this.bakingTime = bakingTime;
        this.sellingPrice = sellingPrice;
    }

    public int getBakeryItemId() {
        return bakeryItemId;
    }

    public void setBakeryItemId(int bakeryItemId) {
        this.bakeryItemId = bakeryItemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCategory() {
    		return category;
    }
    
    public void setCategory(String category) {
    		this.category = category;
    }
    
    public int getBakingTime() { return bakingTime; }
    public void setBakingTime(int bakingTime) { this.bakingTime = bakingTime; }
    
    public double getSellingPrice() {
    		return sellingPrice;
    }
    
    public void setSellingPrice(double sellingPrice) {
    		this.sellingPrice = sellingPrice;
    }
}

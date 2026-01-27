package model;

public class RecipeIngredient {

    private int ingredientId;
    private String name;
    private String unit;
    private double unitPrice;
    private int requiredQuantity;
    private double totalCost;

    public RecipeIngredient(int ingredientId, String name, String unit,
                            double unitPrice, int requiredQuantity) {
        this.ingredientId = ingredientId;
        this.name = name;
        this.unit = unit;
        this.unitPrice = unitPrice;
        this.requiredQuantity = requiredQuantity;
    }

    public int getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(int ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getRequiredQuantity() {
        return requiredQuantity;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
}
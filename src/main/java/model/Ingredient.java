package model;

public class Ingredient {

    private int ingredientId;
    private String name;
    private String unit;    
    private double unitPrice;

    public Ingredient(int ingredientId, String name, String unit, double unitPrice) {
        this.ingredientId = ingredientId;
        this.name = name;
        this.unit = unit;
        this.unitPrice = unitPrice;
    }

    public int getIngredientId() {
        return ingredientId;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

	@Override
	public String toString() {
		return "Ingredient [ingredientId=" + ingredientId + ", name=" + name + ", unit=" + unit + ", unitPrice="
				+ unitPrice + "]";
	}
    
}    
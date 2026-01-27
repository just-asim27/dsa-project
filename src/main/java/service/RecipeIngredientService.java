package service;

import java.util.ArrayList;
import java.util.HashMap;

import dao.RecipeIngredientDAO;
import model.RecipeIngredient;

public class RecipeIngredientService {

    private RecipeIngredientDAO recipeIngredientDAO;
    private HashMap<Integer, ArrayList<RecipeIngredient>> recipeMap;

    public RecipeIngredientService() {
        this.recipeIngredientDAO = new RecipeIngredientDAO();
        this.recipeMap = new HashMap<>();

        ArrayList<Integer> bakeryItemIds = recipeIngredientDAO.getAllBakeryItemIds();

        for (int id : bakeryItemIds) {
            ArrayList<RecipeIngredient> ingredients = recipeIngredientDAO.getRecipeByBakeryItemId(id);
            for (RecipeIngredient ingredient : ingredients) {
                ingredient.setTotalCost(ingredient.getUnitPrice() * ingredient.getRequiredQuantity());
            }
            recipeMap.put(id, ingredients);
        }
    }

    public ArrayList<RecipeIngredient> getRecipeIngredients(int bakeryItemId) {
        return recipeMap.get(bakeryItemId);
    }

    public double getTotalRecipeCost(int bakeryItemId) {
        double total = 0.0;
        for (RecipeIngredient ingredient : recipeMap.get(bakeryItemId)) {
            total += ingredient.getTotalCost();
        }
        return total;
    }
}
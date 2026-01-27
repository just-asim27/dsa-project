package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.RecipeIngredient;
import util.DBConnection;

public class RecipeIngredientDAO {

    private static final String GET_RECIPE_BY_BAKERY_ITEM =
        "SELECT i.ingredient_id, i.name, i.unit, i.unit_price, bi.required_quantity " +
        "FROM bakery_item_ingredients bi " +
        "JOIN ingredients i ON bi.ingredient_id = i.ingredient_id " +
        "WHERE bi.bakery_item_id = ?";

    private static final String GET_ALL_BAKERY_ITEM_IDS =
        "SELECT bakery_item_id FROM bakery_items";

    public ArrayList<RecipeIngredient> getRecipeByBakeryItemId(int bakeryItemId) {

        ArrayList<RecipeIngredient> recipeIngredients = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_RECIPE_BY_BAKERY_ITEM)) {

            ps.setInt(1, bakeryItemId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RecipeIngredient dto = new RecipeIngredient(
                    rs.getInt("ingredient_id"),
                    rs.getString("name"),
                    rs.getString("unit"),
                    rs.getDouble("unit_price"),
                    rs.getInt("required_quantity")
                );

                recipeIngredients.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return recipeIngredients;
    }

    public ArrayList<Integer> getAllBakeryItemIds() {
        ArrayList<Integer> bakeryItemIds = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL_BAKERY_ITEM_IDS)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                bakeryItemIds.add(rs.getInt("bakery_item_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bakeryItemIds;
    }
}

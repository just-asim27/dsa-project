package dao;

import model.Ingredient;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class IngredientDAO {

    public ArrayList<Ingredient> getAllIngredients() {

        ArrayList<Ingredient> ingredients = new ArrayList<>();

        String sql = "SELECT ingredient_id, name, unit, unit_price FROM ingredients";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Ingredient ingredient = new Ingredient(
                        rs.getInt("ingredient_id"),
                        rs.getString("name"),
                        rs.getString("unit"),
                        rs.getDouble("unit_price")
                );

                ingredients.add(ingredient);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ingredients;
    }

    public Ingredient getIngredientById(int ingredientId) {

        String sql = "SELECT ingredient_id, name, unit, unit_price FROM ingredients WHERE ingredient_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ingredientId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Ingredient(
                        rs.getInt("ingredient_id"),
                        rs.getString("name"),
                        rs.getString("unit"),
                        rs.getDouble("unit_price")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}

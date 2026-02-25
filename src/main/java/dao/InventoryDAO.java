package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.DBConnection;
import model.InventoryIngredient;
import java.util.ArrayList;

public class InventoryDAO {

    public int getInventoryIdByUser(int userId) {
        String sql = "SELECT inventory_id FROM inventories WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("inventory_id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int createInventory(int userId) {
        String sql = "INSERT INTO inventories (user_id) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, userId);
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int getIngredientQuantity(int inventoryId, int ingredientId) {
        String sql = "SELECT quantity FROM inventory_ingredients WHERE inventory_id = ? AND ingredient_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, inventoryId);
            stmt.setInt(2, ingredientId);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("quantity");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void updateIngredientQuantity(int inventoryId, int ingredientId, int newQuantity) {
        String sql = "UPDATE inventory_ingredients SET quantity = ? WHERE inventory_id = ? AND ingredient_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, newQuantity);
            stmt.setInt(2, inventoryId);
            stmt.setInt(3, ingredientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addIngredientToInventory(int inventoryId, int ingredientId, int quantity) {
        String sql = "INSERT INTO inventory_ingredients (inventory_id, ingredient_id, quantity) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, inventoryId);
            stmt.setInt(2, ingredientId);
            stmt.setInt(3, quantity);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<InventoryIngredient> getInventoryByUserId(int userId) {
        ArrayList<InventoryIngredient> inventoryList = new ArrayList<>();

        String query = "SELECT i.ingredient_id, i.name, i.unit, i.unit_price, ii.quantity " +
                       "FROM inventories inv " +
                       "JOIN inventory_ingredients ii ON inv.inventory_id = ii.inventory_id " +
                       "JOIN ingredients i ON ii.ingredient_id = i.ingredient_id " +
                       "WHERE inv.user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int ingredientId = rs.getInt("ingredient_id");
                String name = rs.getString("name");
                String unit = rs.getString("unit");
                double unitPrice = rs.getDouble("unit_price");
                int quantity = rs.getInt("quantity");

                InventoryIngredient ingredient =
                        new InventoryIngredient(ingredientId, name, unit, unitPrice, quantity);

                inventoryList.add(ingredient);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return inventoryList;
    }
    
    public void deleteInventoryByUser(int userId) {
        String sql = "DELETE FROM inventories WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}

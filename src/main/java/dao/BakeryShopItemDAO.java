package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.BakeryShopItem;
import util.DBConnection;

public class BakeryShopItemDAO {

    public ArrayList<BakeryShopItem> getUserBakeryItems(int userId) {
        ArrayList<BakeryShopItem> shopItems = new ArrayList<>();

        String sql = "SELECT b.bakery_item_id, b.name, b.selling_price, s.quantity " +
                     "FROM bakery_shop_items s " +
                     "JOIN bakery_items b ON s.bakery_item_id = b.bakery_item_id " +
                     "WHERE s.user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int bakeryItemId = rs.getInt("bakery_item_id");
                String name = rs.getString("name");
                double sellingPrice = rs.getDouble("selling_price");
                int quantity = rs.getInt("quantity");

                BakeryShopItem item = new BakeryShopItem(bakeryItemId, name, sellingPrice, quantity);
                shopItems.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return shopItems;
    }
    
    public void insertShopItem(int userId, BakeryShopItem item) {

        String sql = "INSERT INTO bakery_shop_items (user_id, bakery_item_id, quantity) " +
                     "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, item.getBakeryItemId());
            ps.setInt(3, item.getQuantity());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
  
    public void updateQuantity(int userId, int bakeryItemId, int quantity) {

        String sql = "UPDATE bakery_shop_items " +
                     "SET quantity = ? " +
                     "WHERE user_id = ? AND bakery_item_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, userId);
            ps.setInt(3, bakeryItemId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteAllShopItemsByUser(int userId) {
        String sql = "DELETE FROM bakery_shop_items WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}

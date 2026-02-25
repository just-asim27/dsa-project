package dao;

import model.BakeryItem;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class BakeryItemDAO {

	private static final String GET_ALL_BAKERY_ITEMS =
			"SELECT bakery_item_id, name, description, category, baking_time, selling_price FROM bakery_items";

    public ArrayList<BakeryItem> getAllBakeryItems() {

        ArrayList<BakeryItem> bakeryItems = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(GET_ALL_BAKERY_ITEMS);
             ResultSet rs = ps.executeQuery()) {

        	while (rs.next()) {
        		BakeryItem item = new BakeryItem(
        			    rs.getInt("bakery_item_id"),
        			    rs.getString("name"),
        			    rs.getString("description"),
        			    rs.getString("category"),
        			    rs.getInt("baking_time"), 
        			    rs.getDouble("selling_price")
        			);
        	    bakeryItems.add(item);
        	}

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bakeryItems;
    }
}

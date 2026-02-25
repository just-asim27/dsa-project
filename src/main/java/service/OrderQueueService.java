package service;

import java.util.HashMap;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashSet;
import dao.UserDAO;
import model.Order;
import model.User;
import java.util.ArrayList;
import model.BakeryItem;
import java.util.Random;
import dao.InventoryDAO;
import dao.BakeryShopItemDAO;

public class OrderQueueService {

    private static HashMap<Integer, Queue<Order>> userOrderQueue;
    private UserDAO userDAO = new UserDAO(); 

    public OrderQueueService() {
        if (userOrderQueue == null)
            userOrderQueue = new HashMap<>();
    }

    public void enqueueOrder(int userId, Order order) {
        Queue<Order> queue = getUserOrderQueueOrCreate(userId);

        if (queue.isEmpty()) {
            order.setStartTime(System.currentTimeMillis());
        }

        queue.add(order);
    }

    public Queue<Order> getUserOrderQueueOrCreate(int userId) {
        Queue<Order> queue = userOrderQueue.get(userId);
        if (queue == null) {
            queue = new LinkedList<>();
            userOrderQueue.put(userId, queue);
        }
        return queue;
    }

    public Queue<Order> getUserOrderQueueCopy(int userId) {
        Queue<Order> original = userOrderQueue.get(userId);
        if (original == null) return new LinkedList<>();
        return new LinkedList<>(original);
    }

    public String serveOrder(User user, int orderId) {
        int userId = user.getUserId();

        Queue<Order> queue = userOrderQueue.get(userId);
        if (queue == null || queue.isEmpty()) {
            return "Queue empty";
        }

        Order head = queue.peek();

        if (head.getOrderId() != orderId) {
            return "Cannot serve this order";
        }

        BakeryShopItemService shopService = new BakeryShopItemService(userId);

        boolean served = shopService.serveSingleItem(userId, head.getBakeryItemId());

        if (!served) {
            return "Insufficient stock! Please restock to serve this order.";
        }

        UserService userService = new UserService();
        userService.addRevenue(user, head.getSellingPrice());

        queue.poll(); 

        if (queue.peek() != null) {
            queue.peek().setStartTime(System.currentTimeMillis());
        }

        if (queue.isEmpty()) {
            userOrderQueue.remove(userId);
        }

        return "success";
    }

    public enum OrderStatus {
        ACTIVE,       
        BANKRUPT      
    }

    public OrderStatus processHeadOrder(User user) {
        Queue<Order> queue = userOrderQueue.get(user.getUserId());
        if (queue == null || queue.isEmpty()) return OrderStatus.ACTIVE;

        Order head = queue.peek();
        if (head.getStartTime() == -1) return OrderStatus.ACTIVE; 

        long elapsed = (System.currentTimeMillis() - head.getStartTime()) / 1000;

        if (elapsed >= head.getTotalTimeLimit()) {

            double penalty = head.getSellingPrice() / 2;
            double newRevenue = Math.max(user.getRevenue() - penalty, 0);

            user.setRevenue(newRevenue);
            userDAO.updateRevenue(user.getUserId(), newRevenue);

            queue.poll();

            Order next = queue.peek();
            if (next != null) next.setStartTime(System.currentTimeMillis());

            if (queue.isEmpty()) {
                userOrderQueue.remove(user.getUserId());
            }

            if (newRevenue <= 0) {
            	
            		InventoryDAO inventoryDAO = new InventoryDAO();
            		BakeryShopItemDAO bakeryShopItemDAO = new BakeryShopItemDAO();
            		int userId = user.getUserId();
            		inventoryDAO.deleteInventoryByUser(userId);
            	    bakeryShopItemDAO.deleteAllShopItemsByUser(userId);
            		user.setRevenue(100.0);
            		userDAO.updateRevenue(user.getUserId(), 100.0);

            		return OrderStatus.BANKRUPT;	
            }
        }

        return OrderStatus.ACTIVE;
    }

    public void removeUserQueue(int userId) {
        userOrderQueue.remove(userId);
    }

    public HashSet<Integer> getAllUserIds() {
        return new HashSet<>(userOrderQueue.keySet());
    }
    
    public void fillQueueForUser(int userId, ArrayList<BakeryItem> bakeryItems, int maxOrders, int servingMarginSeconds) {
        Queue<Order> queue = getUserOrderQueueOrCreate(userId);
        Random random = new Random();

        while (queue.size() < maxOrders) {
            BakeryItem item = bakeryItems.get(random.nextInt(bakeryItems.size()));
            int totalTimeLimit = item.getBakingTime() + servingMarginSeconds;

            Order order = new Order(item.getBakeryItemId(), item.getName(), totalTimeLimit, item.getSellingPrice());
            enqueueOrder(userId, order);
        }
    }
}

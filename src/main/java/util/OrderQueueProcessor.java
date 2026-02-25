package util;

import service.OrderQueueService;
import service.BakeryItemService;
import model.Order;
import model.BakeryItem;
import model.User;
import service.OrderQueueService.OrderStatus;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Random;

public class OrderQueueProcessor implements Runnable {

    private OrderQueueService orderQueueService;
    private BakeryItemService bakeryItemService;
    private ArrayList<BakeryItem> bakeryItems;

    private Random random = new Random();
    private int servingMarginSeconds = 15;
    private int MAX_ORDERS_PER_USER = 5;

    public OrderQueueProcessor(OrderQueueService orderService) {
        this.orderQueueService = orderService;
        this.bakeryItemService = new BakeryItemService();
        this.bakeryItems = bakeryItemService.getAllBakeryItems();
    }

    @Override
    public void run() {
        while (true) {
            try {
                for (Integer userId : orderQueueService.getAllUserIds()) {

                    HttpSession session = SessionRegistry.getSession(userId);
                    if (session == null) continue;

                    User sessionUser = (User) session.getAttribute("user");
                    if (sessionUser == null) continue;

                    OrderStatus status = orderQueueService.processHeadOrder(sessionUser);

                    if (status == OrderStatus.BANKRUPT) {
                        session.setAttribute("GAME_OVER", true);
                        orderQueueService.removeUserQueue(userId);
                        SessionRegistry.removeSession(userId);
                        continue;
                    }

                    session.setAttribute("user", sessionUser);

                    Queue<Order> queue = orderQueueService.getUserOrderQueueOrCreate(userId);
                    if (queue.size() < MAX_ORDERS_PER_USER) {
                        BakeryItem item = bakeryItems.get(random.nextInt(bakeryItems.size()));
                        int totalTimeLimit = item.getBakingTime() + servingMarginSeconds;

                        Order order = new Order(
                            item.getBakeryItemId(),
                            item.getName(),
                            totalTimeLimit,
                            item.getSellingPrice()
                        );

                        orderQueueService.enqueueOrder(userId, order);
                    }
                }

                Thread.sleep(1000);

            } catch (InterruptedException e) {
                System.out.println("OrderQueueProcessor stopped.");
                break;
            }
        }
    }

}

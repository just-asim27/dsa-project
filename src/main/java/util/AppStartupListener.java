package util;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import service.BakeryItemQueueService;
import service.OrderQueueService;
import service.UserService;
import model.User;

@WebListener
public class AppStartupListener implements ServletContextListener {

    private Thread bakingQueueThread;
    private Thread orderQueueThread;

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        BakeryItemQueueService bakingService = new BakeryItemQueueService();
        bakingQueueThread = new Thread(new BakingQueueProcessor(bakingService));
        bakingQueueThread.start();

        OrderQueueService orderService = new OrderQueueService();

        UserService userService = new UserService();
        for (User user : userService.getAllUsers()) {
            orderService.getUserOrderQueueOrCreate(user.getUserId());
        }

        orderQueueThread = new Thread(
                new OrderQueueProcessor(orderService) 
        );
        orderQueueThread.start();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        if (bakingQueueThread != null && bakingQueueThread.isAlive()) {
            bakingQueueThread.interrupt();
        }

        if (orderQueueThread != null && orderQueueThread.isAlive()) {
            orderQueueThread.interrupt();
        }
    }
}

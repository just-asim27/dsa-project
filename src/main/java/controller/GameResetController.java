package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import util.SessionRegistry;
import model.BakeryItem;
import model.User;
import service.BakeryItemService;
import service.OrderQueueService;

@WebServlet("/GameResetController")
public class GameResetController extends HttpServlet {
	 private static final long serialVersionUID = 1L;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect(req.getContextPath() + "/pages/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/pages/login.jsp");
            return;
        }
        
        SessionRegistry.addSession(user.getUserId(), session);

        OrderQueueService orderQueueService = new OrderQueueService();
        BakeryItemService bakeryItemService = new BakeryItemService();
        ArrayList<BakeryItem> bakeryItems = bakeryItemService.getAllBakeryItems();
        
        orderQueueService.removeUserQueue(user.getUserId());

        orderQueueService.fillQueueForUser(
            user.getUserId(),
            bakeryItems,
            5,
            15
        );

        session.removeAttribute("GAME_OVER");

        res.sendRedirect(req.getContextPath() + "/pages/dashboard.jsp");
    }
}

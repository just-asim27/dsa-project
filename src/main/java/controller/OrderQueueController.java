package controller;

import java.io.IOException;
import java.util.Queue;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Order;
import model.User;
import service.OrderQueueService;

@WebServlet("/OrderQueueController")
public class OrderQueueController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private OrderQueueService orderQueueService;

    public OrderQueueController() {
        super();
        orderQueueService = new OrderQueueService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String action = request.getParameter("action");

        if ("viewQueue".equals(action)) {
            handleViewQueue(request, response, user);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if ("serveOrder".equals(action)) {

            int orderId = Integer.parseInt(request.getParameter("orderId"));
            String result = orderQueueService.serveOrder(user, orderId);

            if ("success".equals(result)) {
                response.sendRedirect(request.getContextPath() + "/BakeryShopItemController");
            } else {
                session.setAttribute("error", result);
                response.sendRedirect(request.getContextPath() + "/OrderQueueController?action=viewQueue");
            }
        }
    }

    private void handleViewQueue(HttpServletRequest request,
                                 HttpServletResponse response,
                                 User user)
            throws ServletException, IOException {

        Queue<Order> queue = orderQueueService.getUserOrderQueueCopy(user.getUserId());
        request.setAttribute("orderQueue", queue);

        HttpSession session = request.getSession();
        String error = (String) session.getAttribute("error");
        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute("error"); 
        }

        request.getRequestDispatcher("/pages/order-queue.jsp")
               .forward(request, response);
    }
}

package controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;
import model.BakeryShopItem;
import service.BakeryShopItemService;

@WebServlet("/BakeryShopItemController")
public class BakeryShopItemController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BakeryShopItemService bakeryShopService;

    public BakeryShopItemController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null) {
            bakeryShopService = new BakeryShopItemService(user.getUserId());

            ArrayList<BakeryShopItem> shopItems = bakeryShopService.getUserBakeryItems();
            double totalValue = bakeryShopService.calculateTotalShopValue();

            request.setAttribute("shopItems", shopItems);
            request.setAttribute("totalShopValue", totalValue);
        }

        request.getRequestDispatcher("/pages/bakery-shop.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("sortShopItems".equals(action)) {
            handleSortShopItems(request, response);
        }
    }

    private void handleSortShopItems(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String sortType = request.getParameter("sortType");
        ArrayList<BakeryShopItem> sortedShopItems = bakeryShopService.getUserBakeryItems();

        if ("quantityAscending".equals(sortType)) {
            sortedShopItems = bakeryShopService.sortByQuantity(true);
        } else if ("quantityDescending".equals(sortType)) {
            sortedShopItems = bakeryShopService.sortByQuantity(false);
        } else if ("valueAscending".equals(sortType)) {
            sortedShopItems = bakeryShopService.sortByTotalValue(true);
        } else if ("valueDescending".equals(sortType)) {
            sortedShopItems = bakeryShopService.sortByTotalValue(false);
        }

        double totalValue = bakeryShopService.calculateTotalShopValue();

        request.setAttribute("shopItems", sortedShopItems);
        request.setAttribute("totalShopValue", totalValue);

        request.getRequestDispatcher("/pages/bakery-shop.jsp").forward(request, response);
    }
}

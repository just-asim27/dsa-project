package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import model.User;
import model.BakeryItem;
import service.BakeryItemService;

@WebServlet("/BakeryItemController")
public class BakeryItemController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BakeryItemService bakeryItemService;

    public BakeryItemController() {
        super();
        bakeryItemService = new BakeryItemService();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String bakeryItemIdParam = request.getParameter("bakeryItemId");
        if (bakeryItemIdParam != null) {
            handleBakeRequest(request, response);
            return; 
        }

        String category = request.getParameter("category");
        ArrayList<BakeryItem> bakeryItems;

        if (category != null && !category.isEmpty()) {
            bakeryItems = bakeryItemService.filterByCategory(category); 
        } else {
            bakeryItems = bakeryItemService.getAllBakeryItems();
        }

        request.setAttribute("bakeryItems", bakeryItems);
        request.getRequestDispatcher("/pages/production-area.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("sortBakeryItems".equals(action)) {
            handleSortBakeryItems(request, response);
            return;
        } else {
            doGet(request, response);
        }

    }
    
    private void handleSortBakeryItems(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String sortType = request.getParameter("sortType");

        ArrayList<BakeryItem> bakeryItems = bakeryItemService.getAllBakeryItems();

        if (sortType == null || sortType.isEmpty()) {
            bakeryItems = bakeryItemService.getAllBakeryItems();
        } else if ("bakingTimeAsc".equals(sortType)) {
            bakeryItems = bakeryItemService.sortByBakingTime(true);
        } else if ("bakingTimeDesc".equals(sortType)) {
            bakeryItems = bakeryItemService.sortByBakingTime(false);
        } else if ("priceAsc".equals(sortType)) {
            bakeryItems = bakeryItemService.sortBySellingPrice(true);
        } else if ("priceDesc".equals(sortType)) {
            bakeryItems = bakeryItemService.sortBySellingPrice(false);
        }

        request.setAttribute("bakeryItems", bakeryItems);
        request.getRequestDispatcher("/pages/production-area.jsp").forward(request, response);
    }
    
    private void handleBakeRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        int bakeryItemId = Integer.parseInt(request.getParameter("bakeryItemId"));
        BakeryItem bakeryItem = null;

        for (BakeryItem item : bakeryItemService.getAllBakeryItems()) {
            if (item.getBakeryItemId() == bakeryItemId) {
                bakeryItem = item;
                break;
            }
        }

        String result = bakeryItemService.bakeBakeryItem(user, bakeryItem);

        if ("success".equals(result)) {
        	response.sendRedirect(request.getContextPath() + "/BakeryItemQueueController?action=viewQueue");
        } else {
            request.setAttribute("error", result);
            request.setAttribute("bakeryItems", bakeryItemService.getAllBakeryItems());
            request.getRequestDispatcher("/pages/production-area.jsp").forward(request, response);
        }
    }

}

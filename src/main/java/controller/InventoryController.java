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
import model.InventoryIngredient;
import service.InventoryService;

@WebServlet("/InventoryController")
public class InventoryController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private InventoryService inventoryService;

    public InventoryController() {
        super();
        inventoryService = new InventoryService();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null) {
            ArrayList<InventoryIngredient> inventoryList = inventoryService.getUserInventory(user.getUserId());
            double totalValue = inventoryService.calculateTotalInventoryValue(inventoryList);

            request.setAttribute("inventoryList", inventoryList);
            request.setAttribute("totalInventoryValue", totalValue);
        }

        request.getRequestDispatcher("/pages/inventory.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");

        if ("sortInventory".equals(action)) {
            handleSortInventory(request, response);
        }
    }

    private void handleSortInventory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        String sortType = request.getParameter("sortType");

        ArrayList<InventoryIngredient> inventoryList = inventoryService.getUserInventory(user.getUserId());

        if ("quantityAscending".equals(sortType)) {
            inventoryList = inventoryService.sortByQuantity(inventoryList, true);
        } else if ("quantityDescending".equals(sortType)) {
            inventoryList = inventoryService.sortByQuantity(inventoryList, false);
        } else if ("valueAscending".equals(sortType)) {
            inventoryList = inventoryService.sortByTotalValue(inventoryList, true);
        } else if ("valueDescending".equals(sortType)) {
            inventoryList = inventoryService.sortByTotalValue(inventoryList, false);
        }

        double totalValue = inventoryService.calculateTotalInventoryValue(inventoryList);

        request.setAttribute("inventoryList", inventoryList);
        request.setAttribute("totalInventoryValue", totalValue);

        request.getRequestDispatcher("/pages/inventory.jsp").forward(request, response);
    }
}
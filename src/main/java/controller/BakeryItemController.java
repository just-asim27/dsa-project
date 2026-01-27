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
        doGet(request, response);
    }
}

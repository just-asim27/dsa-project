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
import model.Ingredient;
import service.IngredientService;

@WebServlet("/IngredientController")
public class IngredientController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IngredientService ingredientService;

    public IngredientController() {
        super();
        ingredientService = new IngredientService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<Ingredient> ingredients = ingredientService.getAllIngredients();
        request.setAttribute("ingredients", ingredients);
        request.getRequestDispatcher("/pages/ingredient-store.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("buyIngredient".equals(action)) {
            handleBuyIngredient(request, response);
        } else if ("sortIngredients".equals(action)) {
            handleSortIngredients(request, response);
        }
    }

    private void handleBuyIngredient(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        try {
            int ingredientId = Integer.parseInt(request.getParameter("ingredientId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            String result = ingredientService.buyIngredient(user, ingredientId, quantity);

            if ("Bought successfully".equals(result)) {
                session.setAttribute("user", user);
                response.sendRedirect(request.getContextPath() + "/InventoryController");
            } else {
                request.setAttribute("ingredients", ingredientService.getAllIngredients());
                request.setAttribute("error", result);
                request.getRequestDispatcher("/pages/ingredient-store.jsp").forward(request, response);
            }

        } catch (NumberFormatException e) {
            request.setAttribute("ingredients", ingredientService.getAllIngredients());
            request.setAttribute("error", "Invalid input");
            request.getRequestDispatcher("/pages/ingredient-store.jsp").forward(request, response);
        }
    }

    private void handleSortIngredients(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	String sortOrder = request.getParameter("sortOrder");

        ArrayList<Ingredient> ingredients;

        if (sortOrder == null || sortOrder.isEmpty()) {
            ingredients = ingredientService.getAllIngredients();
        } else {
            boolean ascending = "ascending".equals(sortOrder);
            ingredients = ingredientService.getAllIngredientsSortedByPrice(ascending);
        }

        request.setAttribute("ingredients", ingredients);
        request.getRequestDispatcher("/pages/ingredient-store.jsp").forward(request, response);
    }
}

package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.RecipeIngredient;
import model.User;
import service.RecipeIngredientService;

@WebServlet("/RecipeIngredientController")
public class RecipeIngredientController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private RecipeIngredientService recipeIngredientService;

    public RecipeIngredientController() {
        super();
        recipeIngredientService = new RecipeIngredientService();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String bakeryItemIdStr = request.getParameter("bakeryItemId");
        if (bakeryItemIdStr == null) {
            response.sendRedirect(request.getContextPath() + "/pages/production-area.jsp");
            return;
        }

        int bakeryItemId = Integer.parseInt(bakeryItemIdStr);
        ArrayList<RecipeIngredient> recipeList = recipeIngredientService.getRecipeIngredients(bakeryItemId);

        double totalRecipeCost = 0;
        for (RecipeIngredient ingredient : recipeList) {
            totalRecipeCost += ingredient.getTotalCost();
        }

        request.setAttribute("recipeList", recipeList);
        request.setAttribute("totalRecipeCost", totalRecipeCost);

        request.getRequestDispatcher("/pages/recipe-details.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

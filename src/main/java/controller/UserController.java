package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.annotation.WebServlet;
import model.User;
import service.UserService;
import util.SessionRegistry;
import service.OrderQueueService;

@WebServlet("/UserController")
public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService;

    public UserController() {
        super();
        userService = new UserService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("login".equals(action)) {
            handleLogin(request, response);
        } 
        else if ("signup".equals(action)) {
            handleSignup(request, response);
        } 
        else if ("logout".equals(action)) {
            handleLogout(request, response);
        } else if ("updateProfile".equals(action)) {
            handleUpdateProfile(request, response);
        } else if ("deleteProfile".equals(action)) {
            handleDeleteProfile(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
        }
    }

    private void handleLogin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userService.login(username, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            SessionRegistry.addSession(user.getUserId(), session);
            response.sendRedirect(request.getContextPath() + "/pages/dashboard.jsp");
        } else {
            request.setAttribute("error", "Invalid username or password");
            request.getRequestDispatcher("/pages/login.jsp").forward(request, response);
        }
    }

    private void handleSignup(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        String result = userService.signup(name, username, password, confirmPassword);

        if ("Signup successful".equals(result)) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
        } else {
            request.setAttribute("error", result);
            request.getRequestDispatcher("/pages/signup.jsp").forward(request, response);
        }
    }

    private void handleLogout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            User user = (User) session.getAttribute("user");
            if (user != null) {

                OrderQueueService orderQueueService = new OrderQueueService();
                orderQueueService.removeUserQueue(user.getUserId());

                SessionRegistry.removeSession(user.getUserId());
            }
            session.invalidate();
        }

        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    
    private void handleUpdateProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String newName = request.getParameter("newName");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        String result = userService.updateProfile(username, newName, newPassword, confirmPassword);

        if ("Profile updated successfully".equals(result)) {
            User updatedUser = userService.login(username, newPassword);
            if (updatedUser != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", updatedUser);
            }
            response.sendRedirect(request.getContextPath() + "/pages/user-profile.jsp");
        } else {
            request.setAttribute("error", result);
            request.getRequestDispatcher("/pages/update-profile.jsp").forward(request, response);
        }
    }
    
    private void handleDeleteProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String result = userService.deleteProfile(username, password);

        if ("Profile deleted successfully".equals(result)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                User user = (User) session.getAttribute("user");
                if (user != null) {
                    SessionRegistry.removeSession(user.getUserId());
                }
                session.invalidate();
            }
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
        } else {
            request.setAttribute("error", result);
            request.getRequestDispatcher("/pages/confirmation.jsp")
                   .forward(request, response);
        }
    }

}

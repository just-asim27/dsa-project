package service;

import dao.UserDAO;
import java.util.HashMap;
import java.util.HashSet;
import model.User;
import java.util.ArrayList;
import model.BakeryItem;

public class UserService {

    private UserDAO userDAO;
    private HashSet<String> usernameSet;
    private HashMap<String, User> loginMap; 

    public UserService() {
        userDAO = new UserDAO();
        
        usernameSet = new HashSet<>();
        loginMap = new HashMap<>();
        
        ArrayList<User> allUsers = userDAO.getAllUsers(); 

        for (User user : allUsers) {
            usernameSet.add(user.getUsername());
            loginMap.put(user.getUsername(), user);
        }
    }


    public String signup(String name, String username, String password, String confirmPassword) {

        if (!password.equals(confirmPassword)) {
            return "Password and Confirm Password do not match";
        }

        if (usernameSet.contains(username)) {
            return "Username already exists";
        }

        int generatedId = userDAO.insertUserAndReturnId(name, username, password);

        if (generatedId > 0) {
            User newUser = new User(generatedId, name, username, password, 100.0);

            usernameSet.add(username);
            loginMap.put(username, newUser);

            return "Signup successful";
        }

        return "Signup failed";
    }
    
    public User login(String username, String password) {
        User user = loginMap.get(username);

        if (user != null && user.getPassword().equals(password)) {
        	 	 OrderQueueService orderQueueService = new OrderQueueService();
             BakeryItemService bakeryItemService = new BakeryItemService();
             ArrayList<BakeryItem> bakeryItems = bakeryItemService.getAllBakeryItems();
             orderQueueService.fillQueueForUser(user.getUserId(), bakeryItems, 5, 15);
            return user; 
        }

        return null;
    }
    
    public String deleteProfile(String username, String password) {
        User user = loginMap.get(username);

        if (!user.getPassword().equals(password)) {
            return "Password incorrect";
        }

        boolean deleted = userDAO.deleteUserByUsername(username);

        if (deleted) {
            usernameSet.remove(username);
            loginMap.remove(username);
            return "Profile deleted successfully";
        } else {
            return "Delete failed"; 
        }
    }
    
    public String updateProfile(String username, String newName, String newPassword, String confirmPassword) {

        User user = loginMap.get(username);

        if (!newPassword.equals(confirmPassword)) {
            return "Password and confirm password do not match";
        }

        boolean updated = userDAO.updateUser(user.getUserId(), newName, newPassword);

        if (updated) {
            user.setName(newName);
            user.setPassword(newPassword);
            loginMap.put(username, user);

            return "Profile updated successfully";
        } else {
            return "Profile update failed";
        }
    }
    
    public ArrayList<User> getAllUsers() {
        return new ArrayList<>(loginMap.values());
    }
    
    public void addRevenue(User user, double amount) {
        double newRevenue = user.getRevenue() + amount;
        user.setRevenue(newRevenue);
        userDAO.updateRevenue(user.getUserId(), newRevenue);
    }
    
}

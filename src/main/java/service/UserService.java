package service;

import dao.UserDAO;
import java.util.HashMap;
import java.util.HashSet;
import model.User;

public class UserService {

    private UserDAO userDAO;
    private HashSet<String> usernameSet;
    private HashMap<String, User> loginMap; 

    public UserService() {
        userDAO = new UserDAO();
        
        usernameSet = new HashSet<>();
        loginMap = new HashMap<>();
        
        String[] existingUsernames = userDAO.getAllUsernames();

        for (String username : existingUsernames) {
            usernameSet.add(username); 
            User user = userDAO.getUserByUsername(username); 
            if (user != null) {
                loginMap.put(username, user); 
            }
        }
    }

    public String signup(String name, String username, String password, String confirmPassword) {

        if (!password.equals(confirmPassword)) {
            return "Password and Confirm Password do not match";
        }

        if (usernameSet.contains(username)) {
            return "Username already exists";
        }

        boolean inserted = userDAO.insertUser(name, username, password);

        if (inserted) {
            usernameSet.add(username); 
            User newUser = new User(userDAO.getLastInsertedId(), name, username, password, 100.0);
            loginMap.put(username, newUser);

            return "Signup successful";
        } else {
            return "Signup failed";
        }
    }

    
    public User login(String username, String password) {
        User user = loginMap.get(username);

        if (user != null && user.getPassword().equals(password)) {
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


}

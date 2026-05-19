package service;

import model.Buyer;
import model.Seller;
import model.User;

public class UserService {

    public boolean registerUser(String name, String email, String password, String role) {

        for (User u : DataStore.users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("[ERROR] Email already registered.");
                return false;
            }
        }

        User newUser;

        if (role.equals("SELLER")) {
            newUser = new Seller(DataStore.userIdCounter++, name, email, password);
        } else {
            newUser = new Buyer(DataStore.userIdCounter++, name, email, password);
        }

        DataStore.users.add(newUser);
        DataStore.save();

        System.out.println("[SUCCESS] " + name + " registered as " + role + "!");
        return true;

    }

    public User loginUser(String email, String password) {

        for (User u : DataStore.users) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                return u;
            }
        }

        System.out.println("[ERROR] Invalid email or password.");
        return null;

    }

}

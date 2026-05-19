package service;

import model.Offer;
import model.Product;
import model.User;

import java.util.ArrayList;

public class DataStore {

    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Product> products = new ArrayList<>();
    public static ArrayList<Offer> offers = new ArrayList<>();

    public static int userIdCounter = 1;
    public static int productIdCounter = 1;
    public static int offerIdCounter = 1;

    public static void load() {
        users    = FileManager.loadUsers();
        products = FileManager.loadProducts();
        offers   = FileManager.loadOffers();

        for (User u : users) {
            if (u.getId() >= userIdCounter) userIdCounter = u.getId() + 1;
        }

        for (Product p : products) {
            if (p.getId() >= productIdCounter) productIdCounter = p.getId() + 1;
        }

        for (Offer o : offers) {
            if (o.getId() >= offerIdCounter) offerIdCounter = o.getId() + 1;
        }
    }

    public static void save() {
        FileManager.saveUsers(users);
        FileManager.saveProducts(products);
        FileManager.saveOffers(offers);
    }

}

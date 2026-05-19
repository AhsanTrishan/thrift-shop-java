package service;

import model.Buyer;
import model.Offer;
import model.Product;
import model.Seller;
import model.User;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String USERS_FILE = "data/users.txt";
    private static final String PRODUCTS_FILE = "data/products.txt";
    private static final String OFFERS_FILE = "data/offers.txt";

    public static void saveUsers(ArrayList<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (User u : users) {
                writer.write(u.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save users: " + e.getMessage());
        }
    }

    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        File file = new File(USERS_FILE);

        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");
                int id = Integer.parseInt(p[0]);
                String name = p[1];
                String email = p[2];
                String password = p[3];
                String role = p[4];

                if (role.equals("SELLER")) {
                    users.add(new Seller(id, name, email, password));
                } else {
                    users.add(new Buyer(id, name, email, password));
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load users: " + e.getMessage());
        }

        return users;
    }

    public static void saveProducts(ArrayList<Product> products) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PRODUCTS_FILE))) {
            for (Product p : products) {
                writer.write(p.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save products: " + e.getMessage());
        }
    }

    public static ArrayList<Product> loadProducts() {
        ArrayList<Product> products = new ArrayList<>();
        File file = new File(PRODUCTS_FILE);

        if (!file.exists()) return products;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");
                int    id          = Integer.parseInt(p[0]);
                String name        = p[1];
                String description = p[2];
                double price       = Double.parseDouble(p[3]);
                int    sellerId    = Integer.parseInt(p[4]);

                products.add(new Product(id, name, description, price, sellerId));
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load products: " + e.getMessage());
        }

        return products;
    }

    public static void saveOffers(ArrayList<Offer> offers) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OFFERS_FILE))) {
            for (Offer o : offers) {
                writer.write(o.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save offers: " + e.getMessage());
        }
    }

    public static ArrayList<Offer> loadOffers() {
        ArrayList<Offer> offers = new ArrayList<>();
        File file = new File(OFFERS_FILE);

        if (!file.exists()) return offers;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");
                int id = Integer.parseInt(p[0]);
                int buyerId = Integer.parseInt(p[1]);
                int productId = Integer.parseInt(p[2]);
                double discountPercent = Double.parseDouble(p[3]);
                double offeredPrice = Double.parseDouble(p[4]);
                String status = p[5];

                offers.add(new Offer(id, buyerId, productId, discountPercent, offeredPrice, status));
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load offers: " + e.getMessage());
        }

        return offers;
    }

}

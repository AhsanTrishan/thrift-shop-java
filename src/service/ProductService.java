package service;

import model.Offer;
import model.Product;
import model.User;

public class ProductService {

    public void addProduct(String name, String description, double price, int sellerId) {

        Product p = new Product(DataStore.productIdCounter++, name, description, price, sellerId);
        DataStore.products.add(p);
        DataStore.save();

        System.out.println("[SUCCESS] Product \"" + name + "\" added!");

    }

    public void viewAllProducts() {

        System.out.println("\n========== ALL PRODUCTS ==========");

        if (DataStore.products.isEmpty()) {
            System.out.println("  No products available yet.");
            return;
        }

        for (Product p : DataStore.products) {

            String sellerName = "Unknown";

            for (User u : DataStore.users) {
                if (u.getId() == p.getSellerId()) {
                    sellerName = u.getName();
                    break;
                }
            }

            System.out.println("  " + p);
            System.out.println("  Seller: " + sellerName);
            System.out.println("  ----------------------------------");

        }

    }

    public void viewProductsBySeller(int sellerId) {

        System.out.println("\n========== YOUR PRODUCTS ==========");

        boolean found = false;

        for (Product p : DataStore.products) {
            if (p.getSellerId() == sellerId) {
                System.out.println("  " + p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("  You have not listed any products yet.");
        }

    }

    public void viewOffersForSeller(int sellerId) {

        System.out.println("\n========== OFFERS ON YOUR PRODUCTS ==========");

        boolean found = false;

        for (Offer o : DataStore.offers) {
            for (Product p : DataStore.products) {
                if (p.getId() == o.getProductId() && p.getSellerId() == sellerId) {

                    String buyerName = "Unknown";

                    for (User u : DataStore.users) {
                        if (u.getId() == o.getBuyerId()) {
                            buyerName = u.getName();
                            break;
                        }
                    }

                    System.out.println("  " + o + " | Product: " + p.getName() + " | Buyer: " + buyerName);
                    found = true;

                }
            }
        }

        if (!found) {
            System.out.println("  No offers received yet.");
        }

    }

    public double getProductPrice(int productId) {

        for (Product p : DataStore.products) {
            if (p.getId() == productId) {
                return p.getPrice();
            }
        }

        return -1;

    }

}

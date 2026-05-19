package model;

import service.ProductService;

public class Seller extends User {

    private ProductService productService;

    public Seller(int id, String name, String email, String password) {
        super(id, name, email, password, "SELLER");
        this.productService = new ProductService();
    }

    public void displayMenu() {
        System.out.println("\n========== SELLER MENU ==========");
        System.out.println("  1. Add a Product");
        System.out.println("  2. View My Products");
        System.out.println("  3. View Offers on My Products");
        System.out.println("  4. Logout");
        System.out.println("==================================");
    }

    public void addProduct(String name, String desc, double price) {
        productService.addProduct(name, desc, price, this.getId());
    }

    public void viewMyProducts() {
        productService.viewProductsBySeller(this.getId());
    }

    public void viewOffersOnMyProducts() {
        productService.viewOffersForSeller(this.getId());
    }

}

package Main;

import model.Buyer;
import model.Seller;
import model.User;
import service.DataStore;
import service.ProductService;
import service.UserService;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static UserService userService = new UserService();
    static ProductService productService = new ProductService();

    public static void main(String[] args) {

        new java.io.File("data").mkdirs();

        DataStore.load();

        System.out.println("============================================");
        System.out.println("    Welcome to Thrift Shop Manager          ");
        System.out.println("============================================");

        boolean running = true;

        while (running) {

            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> registerUser();
                case 2 -> loginAndShowMenu();
                case 3 -> productService.viewAllProducts();
                case 4 -> {
                    System.out.println("\nGoodbye!");
                    running = false;
                }
                default -> System.out.println("[!] Invalid choice. Try again.");
            }

        }

        scanner.close();

    }

    static void printMainMenu() {
        System.out.println("\n============ MAIN MENU ============");
        System.out.println("  1. Register");
        System.out.println("  2. Login");
        System.out.println("  3. Browse All Products");
        System.out.println("  4. Exit");
        System.out.println("===================================");
    }

    static void registerUser() {

        System.out.println("\n--- REGISTER ---");

        System.out.print("Name     : ");
        String name = scanner.nextLine().trim();

        System.out.print("Email    : ");
        String email = scanner.nextLine().trim();

        System.out.print("Password : ");
        String password = scanner.nextLine().trim();

        System.out.println("Role: 1. Buyer   2. Seller");
        int roleChoice = readInt("Choose: ");
        String role = (roleChoice == 2) ? "SELLER" : "BUYER";

        userService.registerUser(name, email, password, role);

    }

    static void loginAndShowMenu() {

        System.out.println("\n--- LOGIN ---");

        System.out.print("Email    : ");
        String email = scanner.nextLine().trim();

        System.out.print("Password : ");
        String password = scanner.nextLine().trim();

        User user = userService.loginUser(email, password);

        if (user == null) return;

        System.out.println("\nWelcome back, " + user.getName() + "!");

        if (user instanceof Buyer buyer) {
            runBuyerSession(buyer);
        } else if (user instanceof Seller seller) {
            runSellerSession(seller);
        }

    }

    static void runBuyerSession(Buyer buyer) {

        boolean active = true;

        while (active) {

            buyer.displayMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1 -> productService.viewAllProducts();

                case 2 -> {
                    productService.viewAllProducts();
                    int    productId = readInt("Enter Product ID: ");
                    double discount  = readDouble("Enter discount % (e.g. 20): ");
                    buyer.makeOffer(productId, discount);
                }

                case 3 -> buyer.viewMyOffers();

                case 4 -> {
                    System.out.println("Logged out.");
                    active = false;
                }

                default -> System.out.println("[!] Invalid choice.");

            }

        }

    }

    static void runSellerSession(Seller seller) {

        boolean active = true;

        while (active) {

            seller.displayMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1 -> {
                    System.out.print("Product name        : ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Product description : ");
                    String desc = scanner.nextLine().trim();
                    double price = readDouble("Product price (BDT) : ");
                    seller.addProduct(name, desc, price);
                }

                case 2 -> seller.viewMyProducts();

                case 3 -> seller.viewOffersOnMyProducts();

                case 4 -> {
                    System.out.println("Logged out.");
                    active = false;
                }

                default -> System.out.println("[!] Invalid choice.");

            }

        }

    }

    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }

}


package service;

import model.Offer;
import model.Product;

public class OfferService {

    private ProductService productService = new ProductService();

    public void submitOffer(int buyerId, int productId, double discountPercent) {

        if (discountPercent <= 0 || discountPercent >= 100) {
            System.out.println("[ERROR] Discount must be between 1 and 99.");
            return;
        }

        double originalPrice = productService.getProductPrice(productId);

        if (originalPrice == -1) {
            System.out.println("[ERROR] Product not found with ID: " + productId);
            return;
        }

        Product target = null;

        for (Product p : DataStore.products) {
            if (p.getId() == productId) {
                target = p;
                break;
            }
        }

        double offeredPrice = target.getDiscountedPrice(discountPercent);

        Offer offer = new Offer(DataStore.offerIdCounter++, buyerId, productId, discountPercent, offeredPrice, "PENDING");
        DataStore.offers.add(offer);
        DataStore.save();

        System.out.println("\n[SUCCESS] Offer submitted!");
        System.out.println("  Original Price : " + originalPrice + " BDT");
        System.out.println("  Discount       : " + discountPercent + "%");
        System.out.println("  Your Offer     : " + offeredPrice + " BDT");
        System.out.println("  Status         : PENDING");

    }

    public void viewOffersByBuyer(int buyerId) {

        System.out.println("\n========== YOUR OFFERS ==========");

        boolean found = false;

        for (Offer o : DataStore.offers) {
            if (o.getBuyerId() == buyerId) {

                String productName = "Unknown";

                for (Product p : DataStore.products) {
                    if (p.getId() == o.getProductId()) {
                        productName = p.getName();
                        break;
                    }
                }

                System.out.println("  " + o + " | Product: " + productName);
                found = true;

            }
        }

        if (!found) {
            System.out.println("  You have not made any offers yet.");
        }

    }

}

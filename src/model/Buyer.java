package model;

import interfaces.Negotiable;
import service.OfferService;

public class Buyer extends User implements Negotiable {

    private OfferService offerService;

    public Buyer(int id, String name, String email, String password) {
        super(id, name, email, password, "BUYER");
        this.offerService = new OfferService();
    }

    public void displayMenu() {
        System.out.println("\n========== BUYER MENU ==========");
        System.out.println("  1. View All Products");
        System.out.println("  2. Make an Offer");
        System.out.println("  3. View My Offers");
        System.out.println("  4. Logout");
        System.out.println("=================================");
    }

    public void makeOffer(int productId, double discountPercent) {
        offerService.submitOffer(this.getId(), productId, discountPercent);
    }

    public void viewMyOffers() {
        offerService.viewOffersByBuyer(this.getId());
    }

}

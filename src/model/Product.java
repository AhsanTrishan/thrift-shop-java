package model;

import interfaces.Discountable;

public class Product implements Discountable {

    private int id;
    private String name;
    private String description;
    private double price;
    private int sellerId;

    public Product(int id, String name, String description, double price, int sellerId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.sellerId = sellerId;
    }

    
    public double applyDiscount(double discountPercent) {
        this.price = getDiscountedPrice(discountPercent);
        return this.price;
    }

    
    public double getDiscountedPrice(double discountPercent) {
        return price - (price * discountPercent / 100);
    }

    public int    getId() { 
    	return id; 
    	}
    public String getName() { 
    	return name; 
    	}
    public String getDescription() { 
    	return description; 
    	}
    public double getPrice() { 
    	return price;
    	}
    public int    getSellerId() { 
    	return sellerId; 
    	}

    public String toFileString() {
        return id + "," + name + "," + description + "," + price + "," + sellerId;
    }

    public String toString() {
        return "ID: " + id + " | " + name + " | Price: " + price + " BDT | " + description;
    }

}

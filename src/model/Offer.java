package model;

public class Offer {

    private int id;
    private int buyerId;
    private int productId;
    private double discountPercent;
    private double offeredPrice;
    private String status;

    public Offer(int id, int buyerId, int productId, double discountPercent, double offeredPrice, String status) {
        this.id = id;
        this.buyerId = buyerId;
        this.productId = productId;
        this.discountPercent = discountPercent;
        this.offeredPrice = offeredPrice;
        this.status = status;
    }

    public int getId() { 
    	return id; 
      }
    public int getBuyerId() {
    	return buyerId; 
      }
    public int getProductId() { 
    	return productId; 
      }
    public double getDiscountPercent() { 
    	return discountPercent;
      }
    public double getOfferedPrice() { 
    	return offeredPrice; 
      }
    public String getStatus() { 
    	return status; 
      }

    public void setStatus(String status) { 
    	this.status = status; 
      }

    public String toFileString() {
        return id + "," + buyerId + "," + productId + "," + discountPercent + "," + offeredPrice + "," + status;
    }

    public String toString() {
        return "OfferID: " + id + " | ProductID: " + productId + " | Discount: " + discountPercent + "% | Offered: " + offeredPrice + " BDT | Status: " + status;
    }

}

package javaUseCase;

public class Cart 
{
	    private int cartId;
	    private String customerName;
	    private double totalAmount;

	    public Cart(int cartId, String customerName) {
	        this.cartId = cartId;
	        this.customerName = customerName;
	        this.totalAmount = 0.0;
	    }

	    public void addItem(double price) {
	        if (price > 0) {
	            totalAmount += price;
	            System.out.println("Item added: " + price);
	        }
	    }

	    public void removeItem(double price) {
	        if (price > 0 && price <= totalAmount) {
	            totalAmount -= price;
	            System.out.println("Item removed: " + price);
	        }
	    }

	    public void displayCart() 
	    {
	        System.out.println("Cart ID: " + cartId);
	        System.out.println("Customer: " + customerName);
	        System.out.println("Total Amount: " + totalAmount);
	    }
	    public static void main(String[] args) 
	    {
	    	
	        Cart acc1 = new Cart(1001, "Aarthi");
	        acc1.displayCart();
	        acc1.addItem(100);
	        acc1.removeItem(1000);
	    }
	}




package finalmockV2;

public class Product {
    private String productId;
    private String name;
    private double price;

    public Product() {
        this.productId = "Unknown";
        this.name = "Unknown";
        this.price = 0.0;
    }

    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
    public void displayDetails(double discountPercent) {
        displayDetails();
        double totalPrice = price- (price * discountPercent);
        System.out.println("Discounted Price is: " + totalPrice);
    }
}

/*
You are building a backend for an E-Commerce platform.

Create a Java class named 'Product'.
1. Include private attributes: 'productId' (String), 'name' (String), and 'price' (double).
2. Write a default constructor that sets the price to 0.0 and strings to "Unknown".
3. Write an overloaded constructor that takes all three attributes as parameters.
4. Include standard Getters and Setters for all attributes.
5. Implement a method 'displayDetails()' that prints the product ID, name, and price.
6. Implement an overloaded method 'displayDetails(double discountPercentage)' that calculates the discounted price, and prints the original details along with the new discounted price.
 */

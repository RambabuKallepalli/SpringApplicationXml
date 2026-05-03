package org.rambabu.springcore;

public class Product {
    private int productId;
    private String productName;
    private double price;
    private String category;

    public Product() {
        System.out.println("Product - Default Constructor");
    }

    // ProductId
    public int getProductId() {
        System.out.println("Product - get ProductId with value : " + productId);
        return productId;
    }

    public void setProductId(int productId) {
        System.out.println("Product - set ProductId with value : " + productId);
        this.productId = productId;
    }

    // ProductName
    public String getProductName() {
        System.out.println("Product - get ProductName with value : " + productName);
        return productName;
    }

    public void setProductName(String productName) {
        System.out.println("Product - set ProductName with value : " + productName);
        this.productName = productName;
    }

    // Price
    public double getPrice() {
        System.out.println("Product - get Price with value : " + price);
        return price;
    }

    public void setPrice(double price) {
        System.out.println("Product - set Price with value : " + price);
        this.price = price;
    }

    // Category
    public String getCategory() {
        System.out.println("Product - get Category with value : " + category);
        return category;
    }

    public void setCategory(String category) {
        System.out.println("Product - set Category with value : " + category);
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                '}';
    }
}

package org.rambabu.springcore;

import java.util.List;

public class Cart {
    private int cartId;
    private List<Product> productList;
    private double totalValue;
    private String discountCode;

    public Cart() {
        System.out.println("Cart - default Constructor");
    }

    // CartId
    public int getCartId() {
        System.out.println("Cart - get CartId with value : " + cartId);
        return cartId;
    }

    public void setCartId(int cartId) {
        System.out.println("Cart - set CartId with value : " + cartId);
        this.cartId = cartId;
    }

    // ProductList (The Collection Injection)
    public List<Product> getProductList() {
        System.out.println("Cart - get ProductList with value : " + productList);
        return productList;
    }

    public void setProductList(List<Product> productList) {
        System.out.println("Cart - set ProductList with value : " + productList);
        this.productList = productList;
    }

    // TotalValue
    public double getTotalValue() {
        System.out.println("Cart - get TotalValue with value : " + totalValue);
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        System.out.println("Cart - set TotalValue with value : " + totalValue);
        this.totalValue = totalValue;
    }

    // DiscountCode
    public String getDiscountCode() {
        System.out.println("Cart - get DiscountCode with value : " + discountCode);
        return discountCode;
    }

    public void setDiscountCode(String discountCode) {
        System.out.println("Cart - set DiscountCode with value : " + discountCode);
        this.discountCode = discountCode;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cartId=" + cartId +
                ", productList=" + productList +
                ", totalValue=" + totalValue +
                ", discountCode='" + discountCode + '\'' +
                '}';
    }
}

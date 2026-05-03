package org.rambabu.springcore;

public class Order {
    private int orderId;
    private Cart cart;
    private Address address;
    private boolean isPaid;

    public Order() {
        System.out.println("Order - Default Constructor");
    }

    // OrderId
    public int getOrderId() {
        System.out.println("Order - get OrderId with value : " + orderId);
        return orderId;
    }

    public void setOrderId(int orderId) {
        System.out.println("Order - set OrderId with value : " + orderId);
        this.orderId = orderId;
    }

    // Cart (Object Injection / Real DI)
    public Cart getCart() {
        System.out.println("Order - get Cart with value : " + cart);
        return cart;
    }

    public void setCart(Cart cart) {
        System.out.println("Order - set Cart with value : " + cart);
        this.cart = cart;
    }

    // Address (Object Injection / Real DI)
    public Address getAddress() {
        System.out.println("Order - get Address with value : " + address);
        return address;
    }

    public void setAddress(Address address) {
        System.out.println("Order - set Address with value : " + address);
        this.address = address;
    }

    // IsPaid
    public boolean getIsPaid() {
        System.out.println("Order - get isPaid with value : " + isPaid);
        return isPaid;
    }

    public void setIsPaid(boolean isPaid) {
        System.out.println("Order - set isPaid with value : " + isPaid);
        this.isPaid = isPaid;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", cart=" + cart +
                ", address=" + address +
                ", isPaid=" + isPaid +
                '}';
    }
}

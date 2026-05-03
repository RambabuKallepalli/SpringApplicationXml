package org.rambabu.springcore;

public class Address {
    private String street;
    private String city;
    private String state;
    private int zipCode;

    public Address() {
        System.out.println("Address - Default Constructor");
    }

    // Street
    public String getStreet() {
        System.out.println("Address - get Street with value : " + street);
        return street;
    }

    public void setStreet(String street) {
        System.out.println("Address - set Street with value : " + street);
        this.street = street;
    }

    // City
    public String getCity() {
        System.out.println("Address - get City with value : " + city);
        return city;
    }

    public void setCity(String city) {
        System.out.println("Address - set City with value : " + city);
        this.city = city;
    }

    // State
    public String getState() {
        System.out.println("Address - get State with value : " + state);
        return state;
    }

    public void setState(String state) {
        System.out.println("Address - set State with value : " + state);
        this.state = state;
    }

    // ZipCode
    public int getZipCode() {
        System.out.println("Address - get ZipCode with value : " + zipCode);
        return zipCode;
    }

    public void setZipCode(int zipCode) {
        System.out.println("Address - set ZipCode with value : " + zipCode);
        this.zipCode = zipCode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zipCode=" + zipCode +
                '}';
    }
}

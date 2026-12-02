package uk.ac.westminster.products_api;

public class Address {
    //three private fields
    private String street;
    private String city;
    private String postcode;

    // No-arg constructor required by Jackson to create an empty object for POST requests
    public Address() {}

    //Adding the constructors
    public Address(String street, String city, String postcode) {
        this.street = street;
        this.city = city;
        this.postcode = postcode;
    }

    //Adding getters
    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getPostcode() { return postcode; }

}

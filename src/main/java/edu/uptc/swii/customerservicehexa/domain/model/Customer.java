package edu.uptc.swii.customerservicehexa.domain.model;

public class Customer {
    private Integer id;
    private String fistName;
    private String lastName;
    private String address;

    // Default constructor for JSON deserialization
    public Customer() {
    }

    public Customer(Integer id, String fistName, String lastName, String address) {
        this.id = id;
        this.fistName = fistName;
        this.lastName = lastName;
        this.address = address;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return fistName;
    }

    public void setFistName(String fistName) {
        this.fistName = fistName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}

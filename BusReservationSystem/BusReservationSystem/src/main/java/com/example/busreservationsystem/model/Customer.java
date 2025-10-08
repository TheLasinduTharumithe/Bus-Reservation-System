package com.example.busreservationsystem.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;

public class Customer {

    // Fields representing customer data, using JavaFX properties for data binding.
    private final IntegerProperty customerId;
    private final StringProperty customerName;
    private final StringProperty mobileNumber;
    private final StringProperty email;
    private final StringProperty city;
    private final IntegerProperty age;

    /**
     * Default constructor.
     */
    public Customer() {
        this(0, null, null, null, null, 0);
    }

    /**
     * Parameterized constructor to create a customer with specific details.
     */
    public Customer(int customerId, String customerName, String mobileNumber, String email, String city, int age) {
        this.customerId = new SimpleIntegerProperty(customerId);
        this.customerName = new SimpleStringProperty(customerName);
        this.mobileNumber = new SimpleStringProperty(mobileNumber);
        this.email = new SimpleStringProperty(email);
        this.city = new SimpleStringProperty(city);
        this.age = new SimpleIntegerProperty(age);
    }

    // --- Getters, Setters, and Property Methods ---

    // In Customer.java

    @Override
    public String toString() {
        // This format will now appear in the ComboBox: e.g., "1 - John Doe"
        return getCustomerId() + " - " + getCustomerName();
    }

    // Customer ID
    public int getCustomerId() {
        return customerId.get();
    }
    public void setCustomerId(int customerId) {
        this.customerId.set(customerId);
    }
    public IntegerProperty customerIdProperty() {
        return customerId;
    }

    // Customer Name
    public String getCustomerName() {
        return customerName.get();
    }
    public void setCustomerName(String customerName) {
        this.customerName.set(customerName);
    }
    public StringProperty customerNameProperty() {
        return customerName;
    }

    // Mobile Number
    public String getMobileNumber() {
        return mobileNumber.get();
    }
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber.set(mobileNumber);
    }
    public StringProperty mobileNumberProperty() {
        return mobileNumber;
    }

    // Email
    public String getEmail() {
        return email.get();
    }
    public void setEmail(String email) {
        this.email.set(email);
    }
    public StringProperty emailProperty() {
        return email;
    }

    // City
    public String getCity() {
        return city.get();
    }
    public void setCity(String city) {
        this.city.set(city);
    }
    public StringProperty cityProperty() {
        return city;
    }

    // Age
    public int getAge() {
        return age.get();
    }
    public void setAge(int age) {
        this.age.set(age);
    }
    public IntegerProperty ageProperty() {
        return age;
    }

    // The duplicated methods at the end of the file have been removed.
}
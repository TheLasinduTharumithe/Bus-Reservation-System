package com.example.busreservationsystem.dao;

import com.example.busreservationsystem.model.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * CustomerDAO (Data Access Object) handles all database operations related to the Customer entity.
 * This class provides methods for CRUD (Create, Read, Update, Delete) operations
 * on the 'customers' table in the database.
 */
public class CustomerDAO {

    /**
     * Adds a new customer to the database.
     * @param customer The Customer object containing the data to be inserted.
     */
    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers(customer_name, mobile_number, email, city, age) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getCustomerName());
            pstmt.setString(2, customer.getMobileNumber());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getCity());
            pstmt.setInt(5, customer.getAge());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error adding customer: " + e.getMessage());
        }
    }

    /**
     * Retrieves a list of all customers from the database.
     * @return A List of Customer objects.
     */
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("mobile_number"),
                        rs.getString("email"),
                        rs.getString("city"),
                        rs.getInt("age")
                );
                customers.add(customer);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all customers: " + e.getMessage());
        }
        return customers;
    }

    /**
     * Updates an existing customer's information in the database.
     * @param customer The Customer object with updated data.
     */
    public void updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET customer_name = ?, mobile_number = ?, email = ?, city = ?, age = ? WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getCustomerName());
            pstmt.setString(2, customer.getMobileNumber());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getCity());
            pstmt.setInt(5, customer.getAge());
            pstmt.setInt(6, customer.getCustomerId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error updating customer: " + e.getMessage());
        }
    }

    /**
     * Deletes a customer from the database using their ID.
     * @param customerId The ID of the customer to delete.
     */
    public void deleteCustomer(int customerId) {
        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error deleting customer: " + e.getMessage());
        }
    }

    // The duplicate updateCustomer method has been removed from the end of the class.
}
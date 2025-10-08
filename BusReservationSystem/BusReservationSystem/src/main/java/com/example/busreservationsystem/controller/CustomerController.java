package com.example.busreservationsystem.controller;

import com.example.busreservationsystem.model.Customer;
import com.example.busreservationsystem.service.CustomerService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    // FXML UI Components
    @FXML private TableView<Customer> customerTableView;
    @FXML private TableColumn<Customer, Integer> idColumn;
    @FXML private TableColumn<Customer, String> nameColumn;
    @FXML private TableColumn<Customer, String> mobileColumn;
    @FXML private TableColumn<Customer, String> emailColumn;
    @FXML private TableColumn<Customer, String> cityColumn;
    @FXML private TableColumn<Customer, Integer> ageColumn;

    @FXML private TextField nameField;
    @FXML private TextField mobileField;
    @FXML private TextField emailField;
    @FXML private TextField cityField;
    @FXML private TextField ageField;
    @FXML private TextField searchField;

    // ### FIELD ADDED HERE ###
    @FXML private Button toggleSortButton;

    private CustomerService customerService;
    private ObservableList<Customer> masterCustomerList;

    // ### FIELD ADDED HERE ###
    private boolean isSortedNewestFirst = false;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.customerService = new CustomerService();
        configureTableColumns();
        loadCustomerData();
        setupSearchFilter(); // This is called once to set up the listener

        customerTableView.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        populateFields(newSelection);
                    }
                }
        );
    }

    private void configureTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        mobileColumn.setCellValueFactory(new PropertyValueFactory<>("mobileNumber"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
    }

    private void loadCustomerData() {
        List<Customer> customers;
        if (isSortedNewestFirst) {
            customers = customerService.getNewestToOldestCustomers();
            toggleSortButton.setText("Show Oldest First");
        } else {
            customers = customerService.getAllCustomers();
            toggleSortButton.setText("Show Newest First");
        }
        masterCustomerList = FXCollections.observableArrayList(customers);
        // The table's items are set in setupSearchFilter, so we don't need to do it here.
    }

    private void setupSearchFilter() {
        // We load the initial data into the FilteredList
        FilteredList<Customer> filteredData = new FilteredList<>(masterCustomerList, p -> true);

        // Add the listener for search text changes
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(customer -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (customer.getCustomerName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (customer.getEmail().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (customer.getCity().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        SortedList<Customer> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(customerTableView.comparatorProperty());
        customerTableView.setItems(sortedData);
    }

    private void populateFields(Customer customer) {
        nameField.setText(customer.getCustomerName());
        mobileField.setText(customer.getMobileNumber());
        emailField.setText(customer.getEmail());
        cityField.setText(customer.getCity());
        ageField.setText(String.valueOf(customer.getAge()));
    }

    @FXML
    private void handleAddCustomer() {
        if (nameField.getText().isEmpty() || emailField.getText().isEmpty() || ageField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Form Error!", "Please enter all required fields.");
            return;
        }
        try {
            Customer newCustomer = new Customer(0, nameField.getText(), mobileField.getText(), emailField.getText(), cityField.getText(), Integer.parseInt(ageField.getText()));
            boolean success = customerService.registerCustomer(newCustomer);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success!", "Customer registered successfully.");
                loadCustomerData(); // Reload master list with new sort order
                customerTableView.setItems(masterCustomerList); // Re-apply the full list to the table
                setupSearchFilter(); // Re-initialize the filter with the new master list
                clearInputFields();
            } else {
                showAlert(Alert.AlertType.ERROR, "Registration Failed!", "Could not register the customer.");
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input!", "Please enter a valid number for age.");
        }
    }

    @FXML
    private void handleUpdateCustomer() {
        Customer selectedCustomer = customerTableView.getSelectionModel().getSelectedItem();
        if (selectedCustomer == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a customer to update.");
            return;
        }
        try {
            selectedCustomer.setCustomerName(nameField.getText());
            selectedCustomer.setMobileNumber(mobileField.getText());
            selectedCustomer.setEmail(emailField.getText());
            selectedCustomer.setCity(cityField.getText());
            selectedCustomer.setAge(Integer.parseInt(ageField.getText()));
            customerService.updateCustomer(selectedCustomer);
            showAlert(Alert.AlertType.INFORMATION, "Success!", "Customer updated successfully.");
            customerTableView.refresh();
            clearInputFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input!", "Please enter a valid number for age.");
        }
    }

    @FXML
    private void handleDeleteCustomer() {
        Customer selectedCustomer = customerTableView.getSelectionModel().getSelectedItem();
        if (selectedCustomer == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a customer in the table to delete.");
            return;
        }
        customerService.deleteCustomer(selectedCustomer.getCustomerId());
        showAlert(Alert.AlertType.INFORMATION, "Success!", "Customer deleted successfully.");
        loadCustomerData(); // Reload master list
        customerTableView.setItems(masterCustomerList); // Re-apply list
        setupSearchFilter(); // Re-initialize filter
        clearInputFields();
    }

    @FXML
    private void handleGoBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/busreservationsystem/view/MainView.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleToggleSort() {
        isSortedNewestFirst = !isSortedNewestFirst;
        loadCustomerData();
        customerTableView.setItems(masterCustomerList); // Re-apply list
        setupSearchFilter(); // Re-initialize filter after sorting
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearInputFields() {
        nameField.clear();
        mobileField.clear();
        emailField.clear();
        cityField.clear();
        ageField.clear();
        customerTableView.getSelectionModel().clearSelection();
    }
}
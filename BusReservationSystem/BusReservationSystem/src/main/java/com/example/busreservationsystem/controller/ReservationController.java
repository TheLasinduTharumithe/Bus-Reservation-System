package com.example.busreservationsystem.controller;

import com.example.busreservationsystem.model.Bus;
import com.example.busreservationsystem.model.Customer;
import com.example.busreservationsystem.model.Reservation;
import com.example.busreservationsystem.service.BusService;
import com.example.busreservationsystem.service.CustomerService;
import com.example.busreservationsystem.service.ReservationService;
import javafx.collections.FXCollections;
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
import java.time.LocalTime;
import java.util.List;
import java.util.Optional; // Import for Confirmation Dialog
import java.util.ResourceBundle;

public class ReservationController implements Initializable {

    // FXML UI Components
    @FXML private TextField startPointField;
    @FXML private TextField endPointField;
    @FXML private TableView<Bus> busTableView;
    @FXML private TableColumn<Bus, String> busNumberColumn;
    @FXML private TableColumn<Bus, LocalTime> startTimeColumn;
    @FXML private TableColumn<Bus, Double> fareColumn;
    @FXML private ComboBox<Customer> customerComboBox;
    @FXML private TextField seatNumberField;
    @FXML private TableView<Reservation> reservationTableView;
    @FXML private TableColumn<Reservation, Integer> reservationIdColumn;
    @FXML private TableColumn<Reservation, Integer> busIdColumn;
    @FXML private TableColumn<Reservation, Integer> seatNumberColumn;
    @FXML private TableColumn<Reservation, String> statusColumn;

    // Service layer dependencies
    private BusService busService;
    private CustomerService customerService;
    private ReservationService reservationService;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.busService = new BusService();
        this.customerService = new CustomerService();
        this.reservationService = new ReservationService();

        configureBusTable();
        configureReservationTable();
        loadCustomersIntoComboBox();

        customerComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                loadReservationsForCustomer(newVal.getCustomerId());
            }
        });
    }

    private void configureBusTable() {
        busNumberColumn.setCellValueFactory(new PropertyValueFactory<>("busNumber"));
        startTimeColumn.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        fareColumn.setCellValueFactory(new PropertyValueFactory<>("fare"));
    }

    private void configureReservationTable() {
        reservationIdColumn.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        busIdColumn.setCellValueFactory(new PropertyValueFactory<>("busId"));
        seatNumberColumn.setCellValueFactory(new PropertyValueFactory<>("seatNumber"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadCustomersIntoComboBox() {
        List<Customer> customers = customerService.getAllCustomers();
        customerComboBox.setItems(FXCollections.observableArrayList(customers));
    }

    private void loadReservationsForCustomer(int customerId) {
        List<Reservation> reservations = reservationService.getReservationsForCustomer(customerId);
        reservationTableView.setItems(FXCollections.observableArrayList(reservations));
    }

    @FXML
    private void handleSearchBuses() {
        String start = startPointField.getText();
        String end = endPointField.getText();
        if (start == null || start.trim().isEmpty() || end == null || end.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Search Error", "Please enter both start and end points.");
            return;
        }
        List<Bus> buses = busService.findAvailableBuses(start, end);
        busTableView.setItems(FXCollections.observableArrayList(buses));
    }

    // ### THIS IS THE SINGLE, CORRECT VERSION OF THE METHOD ###
    @FXML
    private void handleMakeReservation() {
        Bus selectedBus = busTableView.getSelectionModel().getSelectedItem();
        Customer selectedCustomer = customerComboBox.getSelectionModel().getSelectedItem();
        String seatNumText = seatNumberField.getText();

        if (selectedBus == null || selectedCustomer == null || seatNumText.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Booking Error", "Please select a bus, a customer, and enter a seat number.");
            return;
        }

        try {
            int seatNumber = Integer.parseInt(seatNumText);
            String result = reservationService.makeReservation(selectedCustomer.getCustomerId(), selectedBus.getBusId(), seatNumber);

            // Handle the result from the service layer
            if (result.startsWith("Success")) {
                showAlert(Alert.AlertType.INFORMATION, "Booking Status", result);
                // This is the crucial line that refreshes the table
                loadReservationsForCustomer(selectedCustomer.getCustomerId());
            } else if (result.contains("bus is full")) {
                // Ask user to join the waitlist
                Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
                confirmationAlert.setTitle("Bus Full");
                confirmationAlert.setHeaderText("This bus is full. Would you like to join the waitlist?");
                confirmationAlert.setContentText("You will be notified if a seat becomes available.");

                Optional<ButtonType> option = confirmationAlert.showAndWait();
                if (option.isPresent() && option.get() == ButtonType.OK) {
                    reservationService.addToWaitlist(selectedCustomer.getCustomerId(), selectedBus.getBusId());
                    showAlert(Alert.AlertType.INFORMATION, "Waitlist", "You have been added to the waitlist.");
                }
            } else {
                // Handle other errors like "Seat is already booked"
                showAlert(Alert.AlertType.ERROR, "Booking Status", result);
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a valid seat number.");
        }
    }

    @FXML
    private void handleCancelReservation() {
        Reservation selectedReservation = reservationTableView.getSelectionModel().getSelectedItem();
        if (selectedReservation == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a reservation from the table to cancel.");
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(selectedReservation.getStatus())) {
            showAlert(Alert.AlertType.INFORMATION, "Already Cancelled", "This reservation has already been cancelled.");
            return;
        }
        reservationService.cancelReservation(selectedReservation);
        showAlert(Alert.AlertType.INFORMATION, "Success", "Reservation has been cancelled.");
        loadReservationsForCustomer(selectedReservation.getCustomerId());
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

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
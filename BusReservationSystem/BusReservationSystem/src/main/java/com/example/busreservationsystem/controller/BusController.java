package com.example.busreservationsystem.controller;

import com.example.busreservationsystem.model.Bus;
import com.example.busreservationsystem.service.BusService;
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
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ResourceBundle;

public class BusController implements Initializable {

    // FXML Fields
    @FXML private TableView<Bus> busTableView;
    @FXML private TableColumn<Bus, Integer> busIdColumn;
    @FXML private TableColumn<Bus, String> busNumberColumn;
    @FXML private TableColumn<Bus, Integer> totalSeatsColumn;
    @FXML private TableColumn<Bus, String> startPointColumn;
    @FXML private TableColumn<Bus, String> endPointColumn;
    @FXML private TableColumn<Bus, LocalTime> startTimeColumn;
    @FXML private TableColumn<Bus, Double> fareColumn;
    @FXML private TextField busNumberField;
    @FXML private TextField totalSeatsField;
    @FXML private TextField startPointField;
    @FXML private TextField endPointField;
    @FXML private TextField startTimeField;
    @FXML private TextField fareField;
    @FXML private TextField searchField;

    private BusService busService;
    private ObservableList<Bus> masterBusList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.busService = new BusService();
        configureTableColumns();
        loadBusData();
        setupSearchFilter();

        // Add a listener to the table to populate fields when a row is selected
        busTableView.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        populateFields(newSelection);
                    }
                }
        );
    }

    private void configureTableColumns() {
        busIdColumn.setCellValueFactory(new PropertyValueFactory<>("busId"));
        busNumberColumn.setCellValueFactory(new PropertyValueFactory<>("busNumber"));
        totalSeatsColumn.setCellValueFactory(new PropertyValueFactory<>("totalSeats"));
        startPointColumn.setCellValueFactory(new PropertyValueFactory<>("startPoint"));
        endPointColumn.setCellValueFactory(new PropertyValueFactory<>("endPoint"));
        startTimeColumn.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        fareColumn.setCellValueFactory(new PropertyValueFactory<>("fare"));
    }

    private void loadBusData() {
        masterBusList = FXCollections.observableArrayList(busService.getAllBuses());
        busTableView.setItems(masterBusList);
    }

    private void setupSearchFilter() {
        FilteredList<Bus> filteredData = new FilteredList<>(masterBusList, b -> true);
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(bus -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (bus.getBusNumber().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (bus.getStartPoint().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (bus.getEndPoint().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });
        SortedList<Bus> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(busTableView.comparatorProperty());
        busTableView.setItems(sortedData);
    }

    private void populateFields(Bus bus) {
        busNumberField.setText(bus.getBusNumber());
        totalSeatsField.setText(String.valueOf(bus.getTotalSeats()));
        startPointField.setText(bus.getStartPoint());
        endPointField.setText(bus.getEndPoint());
        startTimeField.setText(bus.getStartTime().toString());
        fareField.setText(String.valueOf(bus.getFare()));
    }

    @FXML
    private void handleAddBus() {
        if (busNumberField.getText().isEmpty() || totalSeatsField.getText().isEmpty() || startPointField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Form Error!", "Please fill in all required fields.");
            return;
        }
        try {
            Bus newBus = new Bus(0, busNumberField.getText(), Integer.parseInt(totalSeatsField.getText()), startPointField.getText(), endPointField.getText(), LocalTime.parse(startTimeField.getText()), Double.parseDouble(fareField.getText()));
            boolean success = busService.registerBus(newBus);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success!", "Bus registered successfully.");
                loadBusData(); // Reload all data
                setupSearchFilter(); // Re-apply the filter setup
                clearInputFields();
            } else {
                showAlert(Alert.AlertType.ERROR, "Registration Failed!", "Could not register the bus.");
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input!", "Please enter valid numbers for seats and fare.");
        } catch (DateTimeParseException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Time Format!", "Please use HH:mm format for start time.");
        }
    }

    @FXML
    private void handleUpdateBus() {
        Bus selectedBus = busTableView.getSelectionModel().getSelectedItem();
        if (selectedBus == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a bus to update.");
            return;
        }
        try {
            selectedBus.setBusNumber(busNumberField.getText());
            selectedBus.setTotalSeats(Integer.parseInt(totalSeatsField.getText()));
            selectedBus.setStartPoint(startPointField.getText());
            selectedBus.setEndPoint(endPointField.getText());
            selectedBus.setStartTime(LocalTime.parse(startTimeField.getText()));
            selectedBus.setFare(Double.parseDouble(fareField.getText()));

            busService.updateBus(selectedBus);

            showAlert(Alert.AlertType.INFORMATION, "Success", "Bus updated successfully.");
            busTableView.refresh(); // Refresh the table view to show changes
            clearInputFields();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please enter valid numbers for seats and fare.");
        } catch (DateTimeParseException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Time Format", "Please use HH:mm format for start time.");
        }
    }

    @FXML
    private void handleDeleteBus() {
        Bus selectedBus = busTableView.getSelectionModel().getSelectedItem();
        if (selectedBus == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a bus to delete.");
            return;
        }
        busService.deleteBus(selectedBus.getBusId());
        showAlert(Alert.AlertType.INFORMATION, "Success!", "Bus deleted successfully.");
        loadBusData(); // Reload all data
        setupSearchFilter(); // Re-apply the filter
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

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearInputFields() {
        busNumberField.clear();
        totalSeatsField.clear();
        startPointField.clear();
        endPointField.clear();
        startTimeField.clear();
        fareField.clear();
        busTableView.getSelectionModel().clearSelection();
    }
}
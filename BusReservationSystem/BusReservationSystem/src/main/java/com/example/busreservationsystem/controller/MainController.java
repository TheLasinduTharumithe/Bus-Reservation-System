package com.example.busreservationsystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    /**
     * Handles the action of clicking the 'Manage Customers' button.
     */
    @FXML
    private void handleCustomerManagement(ActionEvent event) {
        // Correct path, starting with "/"
        loadScene("/com/example/busreservationsystem/view/CustomerView.fxml", event);
    }

    /**
     * Handles the action of clicking the 'Manage Buses' button.
     */
    @FXML
    private void handleBusManagement(ActionEvent event) {
        // Correct path, starting with "/"
        loadScene("/com/example/busreservationsystem/view/BusView.fxml", event);
    }

    /**
     * Handles the action of clicking the 'Make a Reservation' button.
     */
    @FXML
    private void handleReservation(ActionEvent event) {
        // Correct path, starting with "/"
        loadScene("/com/example/busreservationsystem/view/ReservationView.fxml", event);
    }

    /**
     * Handles the action of clicking the 'View Reports' button.
     */
    @FXML
    private void handleReports(ActionEvent event) {
        // Correct path, starting with "/"
        loadScene("/com/example/busreservationsystem/view/ReportView.fxml", event);
    }

    /**
     * Helper method to load and switch to a new scene.
     */
    private void loadScene(String fxmlPath, ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));

            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.err.println("Failed to load scene: " + fxmlPath);
            e.printStackTrace();
        }
    }
}
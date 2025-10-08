package com.example.busreservationsystem.controller;

import com.example.busreservationsystem.model.Customer;
import com.example.busreservationsystem.model.Reservation;
import com.example.busreservationsystem.service.*;
import com.example.busreservationsystem.util.Graph;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class ReportController implements Initializable {

    // FXML UI Components
    @FXML private TableView<Reservation> reservationTableView;
    @FXML private TableColumn<Reservation, Integer> resIdColumn;
    @FXML private TableColumn<Reservation, Integer> customerIdColumn;
    @FXML private TableColumn<Reservation, Integer> busIdColumn;
    @FXML private TableColumn<Reservation, Integer> seatNumColumn;
    @FXML private TableColumn<Reservation, String> statusColumn;
    @FXML private TextArea reportTextArea;
    @FXML private BarChart<String, Number> pathfindingChart;

    // Service layer dependencies
    private ReservationService reservationService;
    private CustomerService customerService;
    private PathfindingService pathfindingService;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.reservationService = new ReservationService();
        this.customerService = new CustomerService();
        this.pathfindingService = new PathfindingService();
        configureReservationTable();
        loadAllReservations();
    }

    private void configureReservationTable() {
        resIdColumn.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        busIdColumn.setCellValueFactory(new PropertyValueFactory<>("busId"));
        seatNumColumn.setCellValueFactory(new PropertyValueFactory<>("seatNumber"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadAllReservations() {
        List<Reservation> reservations = reservationService.getAllReservations();
        reservationTableView.setItems(FXCollections.observableArrayList(reservations));
    }

    @FXML
    private void handleSortComparisonReport() {
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty() || customers.size() < 2) {
            reportTextArea.setText("Not enough customer data to perform a meaningful sort comparison.");
            return;
        }
        List<Customer> listForBubbleSort = new ArrayList<>(customers);
        List<Customer> listForMergeSort = new ArrayList<>(customers);

        SortingAlgorithm bubbleSort = new BubbleSort();
        long startTimeBubble = System.nanoTime();
        bubbleSort.sort(listForBubbleSort);
        long endTimeBubble = System.nanoTime();
        long bubbleSortDuration = (endTimeBubble - startTimeBubble) / 1_000_000;

        SortingAlgorithm mergeSort = new MergeSort();
        long startTimeMerge = System.nanoTime();
        mergeSort.sort(listForMergeSort);
        long endTimeMerge = System.nanoTime();
        long mergeSortDuration = (endTimeMerge - startTimeMerge) / 1_000_000;

        StringBuilder report = new StringBuilder();
        report.append("--- Sorting Algorithm Performance Comparison ---\n");
        report.append("Dataset Size: ").append(customers.size()).append(" customers\n\n");
        report.append("1. Bubble Sort (O(n^2)):\n");
        report.append("   - Time taken: ").append(bubbleSortDuration).append(" ms\n\n");
        report.append("2. Merge Sort (O(n log n)):\n");
        report.append("   - Time taken: ").append(mergeSortDuration).append(" ms\n\n");
        report.append("Conclusion: Merge Sort is significantly faster for this dataset, as expected due to its superior time complexity.");
        reportTextArea.setText(report.toString());
    }

    @FXML
    private void handlePathfindingReport() {
        // 1. Create a sample graph
        Graph graph = new Graph();
        graph.addEdge("Matara", "Galle", 45);
        graph.addEdge("Galle", "Colombo", 120);
        graph.addEdge("Matara", "Hambantota", 60);
        graph.addEdge("Hambantota", "Colombo", 180);
        graph.addEdge("Galle", "Hambantota", 100);

        String startNode = "Matara";

        // 2. Run algorithms to get the results
        Map<String, Integer> dijkstraResult = pathfindingService.findShortestPathDijkstra(graph, startNode);
        Map<String, Integer> bellmanFordResult = pathfindingService.findShortestPathBellmanFord(graph, startNode);

        // 3. Populate the Bar Chart with Dijkstra's results
        pathfindingChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Travel Time from " + startNode);
        for (Map.Entry<String, Integer> entry : dijkstraResult.entrySet()) {
            if (entry.getValue() > 0) { // Don't chart the distance to itself (0)
                series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
            }
        }
        pathfindingChart.getData().add(series);

        // 4. Build and display the text report
        StringBuilder report = new StringBuilder();
        report.append("--- Shortest Path Algorithm Analysis ---\n");
        report.append("Starting from: ").append(startNode).append("\n\n");
        report.append("1. Dijkstra's Algorithm Results:\n");
        dijkstraResult.forEach((city, distance) -> report.append("   - To ").append(city).append(": ").append(distance).append(" minutes\n"));
        report.append("\n2. Bellman-Ford Algorithm Results:\n");
        bellmanFordResult.forEach((city, distance) -> report.append("   - To ").append(city).append(": ").append(distance).append(" minutes\n"));
        reportTextArea.setText(report.toString());
    }

    @FXML
    private void handlePeekStack() {
        Customer mostRecent = customerService.peekMostRecentCustomer();
        Alert infoAlert = new Alert(Alert.AlertType.INFORMATION);
        infoAlert.setTitle("Most Recent Customer");
        if (mostRecent != null) {
            infoAlert.setHeaderText("Peeking at the top of the Customer Stack:");
            infoAlert.setContentText("ID: " + mostRecent.getCustomerId() + "\n" + "Name: " + mostRecent.getCustomerName() + "\n" + "Email: " + mostRecent.getEmail());
        } else {
            infoAlert.setHeaderText("No Customers Found");
            infoAlert.setContentText("The customer list is empty.");
        }
        infoAlert.showAndWait();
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
}
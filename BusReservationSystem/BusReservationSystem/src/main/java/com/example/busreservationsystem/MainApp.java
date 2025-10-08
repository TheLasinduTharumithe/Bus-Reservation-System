package com.example.busreservationsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.IOException;

public class MainApp extends Application {

    // In MainApp.java

    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/busreservationsystem/view/MainView.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            // ### THIS IS THE FIX ###
            // Manually add the stylesheet to the scene when the app starts.
            scene.getStylesheets().add(getClass().getResource("/com/example/busreservationsystem/view/styles.css").toExternalForm());

            primaryStage.setTitle("Bus Reservation System");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (IOException | NullPointerException e) {
            // Added NullPointerException catch in case the CSS file is still not found
            System.err.println("Failed to load initial scene or stylesheet.");
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}
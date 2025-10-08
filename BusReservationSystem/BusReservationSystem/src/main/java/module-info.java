module com.example.busreservationsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // For database access

    // This allows JavaFX to access your model classes for table views.
    opens com.example.busreservationsystem.model to javafx.base;

    // This allows JavaFX to create and manage your controller classes.
    opens com.example.busreservationsystem.controller to javafx.fxml;

    // This allows JavaFX to load the application.
    exports com.example.busreservationsystem;
}
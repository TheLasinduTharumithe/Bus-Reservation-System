package com.example.busreservationsystem.util;

/**
 * A utility class to hold application-wide constant values.
 * This class is not meant to be instantiated.
 * Using constants helps avoid "magic strings" and "magic numbers" in the code,
 * making the application more readable, maintainable, and less prone to typos.
 */
public final class Constants {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private Constants() {
        // This constructor is intentionally left empty.
    }

    // --- Reservation Statuses ---
    // These constants are used to ensure consistency when setting or checking the status of a reservation.
    public static final String STATUS_CONFIRMED = "CONFIRMED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_WAITLISTED = "WAITLISTED";


    // --- UI-related Titles ---
    // Can be used for window titles or alert dialogs.
    public static final String APP_TITLE = "Bus Reservation System";
    public static final String ERROR_ALERT_TITLE = "Error";
    public static final String SUCCESS_ALERT_TITLE = "Success";
    public static final String CONFIRMATION_ALERT_TITLE = "Confirmation";

}
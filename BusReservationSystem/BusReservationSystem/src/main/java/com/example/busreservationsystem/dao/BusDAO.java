package com.example.busreservationsystem.dao;

import com.example.busreservationsystem.model.Bus;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

/**
 * BusDAO (Data Access Object) handles all database operations related to the Bus entity.
 * It provides methods for CRUD (Create, Read, Update, Delete) operations
 * on the 'buses' table in the database.
 */
public class BusDAO {

    /**
     * Adds a new bus to the database.
     * @param bus The Bus object containing the data to be inserted.
     */
    public void addBus(Bus bus) {
        String sql = "INSERT INTO buses(bus_number, total_seats, start_point, end_point, start_time, fare) VALUES(?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, bus.getBusNumber());
            pstmt.setInt(2, bus.getTotalSeats());
            pstmt.setString(3, bus.getStartPoint());
            pstmt.setString(4, bus.getEndPoint());
            // Convert java.time.LocalTime to java.sql.Time for the database
            pstmt.setTime(5, Time.valueOf(bus.getStartTime()));
            pstmt.setDouble(6, bus.getFare());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding bus: " + e.getMessage());
        }
    }

    /**
     * Retrieves a list of all buses from the database.
     * @return A List of Bus objects.
     */
    public List<Bus> getAllBuses() {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM buses";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // The mapResultSetToBus method reduces code duplication
                buses.add(mapResultSetToBus(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all buses: " + e.getMessage());
        }
        return buses;
    }

    /**
     * Finds buses based on a specific starting point and ending point.
     * This method directly supports the "Customer can search for buses" requirement.
     * @param startPoint The starting location of the route.
     * @param endPoint The ending location of the route.
     * @return A List of matching Bus objects.
     */
    public List<Bus> findBusesByRoute(String startPoint, String endPoint) {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM buses WHERE start_point = ? AND end_point = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, startPoint);
            pstmt.setString(2, endPoint);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    buses.add(mapResultSetToBus(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding buses by route: " + e.getMessage());
        }
        return buses;
    }

    /**
     * Deletes a bus from the database.
     * @param busId The ID of the bus to delete.
     */
    public void deleteBus(int busId) {
        String sql = "DELETE FROM buses WHERE bus_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, busId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting bus: " + e.getMessage());
        }
    }

    /**
     * Helper method to map a ResultSet row to a Bus object.
     * This avoids code repetition in methods that retrieve bus data.
     * @param rs The ResultSet to map from.
     * @return A new Bus object.
     * @throws SQLException if a database access error occurs.
     */
    private Bus mapResultSetToBus(ResultSet rs) throws SQLException {
        return new Bus(
                rs.getInt("bus_id"),
                rs.getString("bus_number"),
                rs.getInt("total_seats"),
                rs.getString("start_point"),
                rs.getString("end_point"),
                // Convert java.sql.Time from the database back to java.time.LocalTime
                rs.getTime("start_time").toLocalTime(),
                rs.getDouble("fare")
        );
    }
    public void updateBus(Bus bus) {
        String sql = "UPDATE buses SET bus_number = ?, total_seats = ?, start_point = ?, end_point = ?, start_time = ?, fare = ? WHERE bus_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, bus.getBusNumber());
            pstmt.setInt(2, bus.getTotalSeats());
            pstmt.setString(3, bus.getStartPoint());
            pstmt.setString(4, bus.getEndPoint());
            pstmt.setTime(5, java.sql.Time.valueOf(bus.getStartTime()));
            pstmt.setDouble(6, bus.getFare());
            pstmt.setInt(7, bus.getBusId());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating bus: " + e.getMessage());
        }
    }
}
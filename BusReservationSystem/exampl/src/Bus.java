import java.time.LocalTime;

public class Bus {
    private int busId;
    private String busNumber;
    private int totalSeats;
    private String startPoint;
    private String endPoint;
    private LocalTime startTime;
    private double fare;

    public Bus(int busId, String busNumber, int totalSeats, String startPoint, String endPoint, LocalTime startTime, double fare) {
        this.busId = busId;
        this.busNumber = busNumber;
        this.totalSeats = totalSeats;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.startTime = startTime;
        this.fare = fare;
    }

    // Getters
    public String getBusNumber() { return busNumber; }
    public int getTotalSeats() { return totalSeats; }
    public String getStartPoint() { return startPoint; }
    public String getEndPoint() { return endPoint; }
    public LocalTime getStartTime() { return startTime; }
    public double getFare() { return fare; }

    @Override
    public String toString() {
        return "Bus Number: " + busNumber +
                ", Route: " + startPoint + " -> " + endPoint +
                ", Time: " + startTime +
                ", Seats: " + totalSeats +
                ", Fare: Rs. " + fare;
    }
}

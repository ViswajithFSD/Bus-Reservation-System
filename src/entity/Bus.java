package entity;

public class Bus {

    private int busNumber;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;

    // Constructor
    public Bus(int busNumber, String source,
               String destination, int totalSeats) {

        this.busNumber = busNumber;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    // Getters
    public int getBusNumber() {
        return busNumber;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    // Seat update methods
    public void bookSeats(int seats) {
        availableSeats -= seats;
    }

    public void cancelSeats(int seats) {
        availableSeats += seats;
    }

    @Override
    public String toString() {

        return "Bus No: " + busNumber +
                " | From: " + source +
                " | To: " + destination +
                " | Available Seats: " + availableSeats;
    }
}
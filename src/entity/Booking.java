package entity;

public class Booking {

    private Passenger passenger;
    private Bus bus;
    private int seatsBooked;

    public Booking(Passenger passenger,
                   Bus bus,
                   int seatsBooked) {

        this.passenger = passenger;
        this.bus = bus;
        this.seatsBooked = seatsBooked;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Bus getBus() {
        return bus;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    @Override
    public String toString() {

        return "Passenger: " +
                passenger.getPassengerName() +
                " | Bus No: " +
                bus.getBusNumber() +
                " | Seats: " +
                seatsBooked;
    }
}
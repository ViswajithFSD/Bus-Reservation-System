package service;

import entity.Booking;
import entity.Bus;
import entity.Passenger;
import util.FileUtil;

import java.util.ArrayList;

public class BookingService {

    // Stores all bookings
    private ArrayList<Booking> bookings = new ArrayList<>();

    // Book Ticket
    public void bookTicket(Passenger passenger,
                           Bus bus,
                           int seats) {

        // Check seat availability
        if (bus.getAvailableSeats() >= seats) {

            // Reduce seats
            bus.bookSeats(seats);

            // Create booking object
            Booking booking = new Booking(
                    passenger,
                    bus,
                    seats
            );

            // Store booking
            bookings.add(booking);

            // Save booking to file
            FileUtil.saveBooking(booking);

            System.out.println(
                    "Ticket Booked Successfully!"
            );

        } else {

            System.out.println(
                    "Not Enough Seats Available."
            );
        }
    }

    // View All Bookings
    public void viewBookings() {

        if (bookings.isEmpty()) {

            System.out.println("No Bookings Found.");

            return;
        }

        System.out.println(
                "\n===== BOOKING DETAILS ====="
        );

        for (Booking booking : bookings) {

            System.out.println(booking);
        }
    }

    // Cancel Booking
    public void cancelBooking(String passengerName) {

        Booking bookingToRemove = null;

        for (Booking booking : bookings) {

            if (booking.getPassenger()
                    .getPassengerName()
                    .equalsIgnoreCase(passengerName)) {

                // Restore seats
                booking.getBus()
                        .cancelSeats(
                                booking.getSeatsBooked()
                        );

                bookingToRemove = booking;

                break;
            }
        }

        if (bookingToRemove != null) {

            bookings.remove(bookingToRemove);

            System.out.println(
                    "Booking Cancelled Successfully!"
            );

        } else {

            System.out.println(
                    "Booking Not Found."
            );
        }
    }
}
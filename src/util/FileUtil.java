package util;

import entity.Booking;
import entity.Bus;

import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {

    // Save bus data
    public static void saveBus(Bus bus) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "buses.txt",
                            true
                    );

            fw.write(
                    bus.getBusNumber() + "," +
                            bus.getSource() + "," +
                            bus.getDestination() + "," +
                            bus.getTotalSeats() + "," +
                            bus.getAvailableSeats() +
                            "\n"
            );

            fw.close();

        } catch (IOException e) {

            System.out.println(
                    "Error Saving Bus Data."
            );
        }
    }

    // Save booking data
    public static void saveBooking(
            Booking booking
    ) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "bookings.txt",
                            true
                    );

            fw.write(
                    booking.getPassenger()
                            .getPassengerName() +
                            "," +
                            booking.getBus()
                                    .getBusNumber() +
                            "," +
                            booking.getSeatsBooked() +
                            "\n"
            );

            fw.close();

        } catch (IOException e) {

            System.out.println(
                    "Error Saving Booking Data."
            );
        }
    }
}
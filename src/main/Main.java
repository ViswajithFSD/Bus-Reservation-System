package main;

import entity.Bus;
import entity.Passenger;
import service.BookingService;
import service.BusService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BusService busService = new BusService();

        BookingService bookingService =
                new BookingService();

        while (true) {

            System.out.println(
                    "\n===== BUS RESERVATION SYSTEM ====="
            );

            System.out.println("1. Add Bus");
            System.out.println("2. View Buses");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Bookings");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ADD BUS
                case 1:

                    System.out.print(
                            "Enter Bus Number: "
                    );

                    int busNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Source: "
                    );

                    String source = sc.nextLine();

                    System.out.print(
                            "Enter Destination: "
                    );

                    String destination =
                            sc.nextLine();

                    System.out.print(
                            "Enter Total Seats: "
                    );

                    int totalSeats =
                            sc.nextInt();

                    Bus bus = new Bus(
                            busNumber,
                            source,
                            destination,
                            totalSeats
                    );

                    busService.addBus(bus);

                    break;

                // VIEW BUSES
                case 2:

                    busService.viewBuses();

                    break;

                // BOOK TICKET
                case 3:

                    System.out.print(
                            "Enter Passenger Name: "
                    );

                    sc.nextLine();

                    String passengerName =
                            sc.nextLine();

                    System.out.print(
                            "Enter Bus Number: "
                    );

                    int bookingBusNumber =
                            sc.nextInt();

                    System.out.print(
                            "Enter Seats To Book: "
                    );

                    int seats =
                            sc.nextInt();

                    Bus foundBus =
                            busService.searchBus(
                                    bookingBusNumber
                            );

                    if (foundBus != null) {

                        Passenger passenger =
                                new Passenger(
                                        passengerName
                                );

                        bookingService.bookTicket(
                                passenger,
                                foundBus,
                                seats
                        );

                    } else {

                        System.out.println(
                                "Bus Not Found."
                        );
                    }

                    break;

                // VIEW BOOKINGS
                case 4:

                    bookingService.viewBookings();

                    break;

                // CANCEL BOOKING
                case 5:

                    System.out.print(
                            "Enter Passenger Name: "
                    );

                    sc.nextLine();

                    String cancelName =
                            sc.nextLine();

                    bookingService.cancelBooking(
                            cancelName
                    );

                    break;

                // EXIT
                case 6:

                    System.out.println(
                            "Thank You!"
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice."
                    );
            }
        }
    }
}
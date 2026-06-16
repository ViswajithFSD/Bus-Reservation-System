package service;

import entity.Bus;
import util.FileUtil;

import java.util.ArrayList;

public class BusService {

    // Stores all buses
    private ArrayList<Bus> buses = new ArrayList<>();

    // Add Bus
    public void addBus(Bus bus) {

        buses.add(bus);

        // Save to file
        FileUtil.saveBus(bus);

        System.out.println(
                "Bus Added Successfully!"
        );
    }

    // View All Buses
    public void viewBuses() {

        if (buses.isEmpty()) {

            System.out.println("No Buses Available.");

            return;
        }

        System.out.println("\n===== AVAILABLE BUSES =====");

        for (Bus bus : buses) {

            System.out.println(bus);
        }
    }

    // Search Bus By Number
    public Bus searchBus(int busNumber) {

        for (Bus bus : buses) {

            if (bus.getBusNumber() == busNumber) {

                return bus;
            }
        }

        return null;
    }
}

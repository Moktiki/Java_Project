

import java.util.ArrayList;

public class ParkingLot {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private boolean[] slots = new boolean[26];

    // Allocate parking slot according to vehicle type
    public int allocateSlot(String type) {

        int start = 0;
        int end = 0;

        if (type.equalsIgnoreCase("Bike")) {
            start = 1;
            end = 10;
        }
        else if (type.equalsIgnoreCase("Car")) {
            start = 11;
            end = 20;
        }
        else if (type.equalsIgnoreCase("EV")) {
            start = 21;
            end = 25;
        }
        else {
            return -1;
        }

        for (int i = start; i <= end; i++) {
            if (!slots[i]) {
                slots[i] = true;
                return i;
            }
        }

        return -1;
    }

    // Park a vehicle
    public void parkVehicle(String number, String type) {

        for (Vehicle v : vehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(number)) {
                System.out.println("Vehicle is already parked!");
                return;
            }
        }

        int slot = allocateSlot(type);

        if (slot == -1) {
            System.out.println("No suitable parking slot available!");
            return;
        }

        Vehicle v = new Vehicle(number, type, slot);
        vehicles.add(v);

        System.out.println("\nVehicle parked successfully!");
        System.out.println("Assigned Slot: " + slot);
    }

    // Remove vehicle
    public void removeVehicle(String number) {

        for (int i = 0; i < vehicles.size(); i++) {

            Vehicle v = vehicles.get(i);

            if (v.getVehicleNumber().equalsIgnoreCase(number)) {

                long duration = v.getParkingDuration();

                System.out.println("\nVehicle removed successfully!");
                System.out.println("Vehicle Number: " + number);
                System.out.println("Slot Number: " + v.getSlotNumber());
                System.out.println("Parking Duration: " + duration + " minutes");

                slots[v.getSlotNumber()] = false;
                vehicles.remove(i);

                return;
            }
        }

        System.out.println("Vehicle not found!");
    }

    // Display parking slots
    public void displaySlots() {

        System.out.println("\n----- PARKING SLOT STATUS -----");

        for (int i = 1; i <= 25; i++) {

            if (slots[i]) {
                System.out.println("Slot " + i + " : Occupied");
            }
            else {
                System.out.println("Slot " + i + " : Available");
            }
        }
    }

    // Display parked vehicles
    public void displayVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("\nNo vehicles are currently parked.");
            return;
        }

        System.out.println("\n----- PARKED VEHICLES -----");

        for (Vehicle v : vehicles) {
            v.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Generate occupancy report
    public void occupancyReport() {

        int occupied = vehicles.size();
        int total = 25;
        int available = total - occupied;

        double percentage = (occupied * 100.0) / total;

        System.out.println("\n----- PARKING REPORT -----");
        System.out.println("Total Slots: " + total);
        System.out.println("Occupied Slots: " + occupied);
        System.out.println("Available Slots: " + available);
        System.out.println("Occupancy: " + percentage + "%");
    }
}

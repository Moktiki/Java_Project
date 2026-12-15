import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingLot {
    private final ArrayList<Vehicle> vehicles = new ArrayList<>();
    private final boolean[] slots = new boolean[26];

    public int allocateSlot(String type) {
        int start, end;
        if (type.equalsIgnoreCase("Bike")) { start = 1; end = 10; }
        else if (type.equalsIgnoreCase("Car")) { start = 11; end = 20; }
        else if (type.equalsIgnoreCase("EV")) { start = 21; end = 25; }
        else return -1;

        for (int i = start; i <= end; i++) {
            if (!slots[i]) { slots[i] = true; return i; }
        }
        return -1;
    }

    public String parkVehicle(String number, String type) {
        if (number == null || number.trim().isEmpty())
            return "Enter a vehicle number.";
        for (Vehicle v : vehicles)
            if (v.getVehicleNumber().equalsIgnoreCase(number.trim()))
                return "This vehicle is already parked.";

        int slot = allocateSlot(type);
        if (slot == -1) return "No suitable " + type + " slot is available.";

        vehicles.add(new Vehicle(number.trim().toUpperCase(), type, slot));
        return "Vehicle parked successfully. Assigned slot: " + slot;
    }

    public String removeVehicle(String number) {
        if (number == null || number.trim().isEmpty()) return "Enter a vehicle number.";
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (v.getVehicleNumber().equalsIgnoreCase(number.trim())) {
                long duration = v.getParkingDuration();
                int slot = v.getSlotNumber();
                slots[slot] = false;
                vehicles.remove(i);
                return "Vehicle " + number.trim().toUpperCase()
                    + " removed. Slot: " + slot
                    + ", parked for " + duration + " minute(s).";
            }
        }
        return "Vehicle not found.";
    }

    public List<Vehicle> getVehicles() {
        return Collections.unmodifiableList(new ArrayList<>(vehicles));
    }

    public boolean isSlotOccupied(int slot) { return slots[slot]; }
    public int getOccupiedCount() { return vehicles.size(); }
    public int getAvailableCount() { return 25 - vehicles.size(); }
    public double getOccupancyPercentage() { return vehicles.size() * 100.0 / 25; }
}

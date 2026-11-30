
import java.time.LocalDateTime;
import java.time.Duration;

public class Vehicle {
    private String vehicleNumber;
    private String vehicleType;
    private int slotNumber;
    private LocalDateTime entryTime;

    public Vehicle(String vehicleNumber, String vehicleType,
                   int slotNumber) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.slotNumber = slotNumber;
        this.entryTime = LocalDateTime.now();
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public long getParkingDuration() {
        return Duration.between(
            entryTime, LocalDateTime.now()
        ).toMinutes();
    }

    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Slot: " + slotNumber);
        System.out.println("Entry Time: " + entryTime);
        System.out.println("Duration: " + getParkingDuration() + " minutes");
    }
}

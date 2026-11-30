
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ParkingLot parking = new ParkingLot();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   SMART CAMPUS PARKING SYSTEM");
            System.out.println("================================");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display Parking Slots");
            System.out.println("4. Display Parked Vehicles");
            System.out.println("5. Occupancy Report");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.nextLine();

                    System.out.println("Select Vehicle Type:");
                    System.out.println("1. Bike");
                    System.out.println("2. Car");
                    System.out.println("3. EV");

                    int typeChoice = sc.nextInt();
                    sc.nextLine();

                    String type = "";

                    if (typeChoice == 1) {
                        type = "Bike";
                    }
                    else if (typeChoice == 2) {
                        type = "Car";
                    }
                    else if (typeChoice == 3) {
                        type = "EV";
                    }
                    else {
                        System.out.println("Invalid vehicle type!");
                        break;
                    }

                    parking.parkVehicle(number, type);
                    break;

                case 2:

                    System.out.print("Enter Vehicle Number: ");
                    String removeNumber = sc.nextLine();

                    parking.removeVehicle(removeNumber);
                    break;

                case 3:

                    parking.displaySlots();
                    break;

                case 4:

                    parking.displayVehicles();
                    break;

                case 5:

                    parking.occupancyReport();
                    break;

                case 6:

                    System.out.println("Thank you for using Campus Parking!");
                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}

import java.util.Scanner;

public class BikeSharingApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BikeSharingManager manager = new BikeSharingManager();

        manager.addBike(new Bike("B01", 0, 1), 0, 1);
        manager.addBike(new Bike("B02", 1, 3), 1, 3);
        manager.addBike(new Bike("B03", 2, 0), 2, 0);
        manager.addBike(new Bike("B04", 3, 2), 3, 2);
        manager.addBike(new Bike("B05", 4, 4), 4, 4);
        manager.addBike(new Bike("B06", 0, 4), 0, 4);
        manager.addBike(new Bike("B07", 2, 3), 2, 3);
        manager.addBike(new Bike("B08", 4, 1), 4, 1);

        int choice;

        System.out.println("Welcome to the Campus Bike-Sharing Service!");

        do {
            System.out.println("\nCAMPUS BIKE-SHARING SERVICE");
            System.out.println("1. View campus bicycle map");
            System.out.println("2. Find the nearest available bicycle");
            System.out.println("3. Rent a bicycle");
            System.out.println("4. Rent the nearest available bicycle");
            System.out.println("5. Return a bicycle");
            System.out.println("6. View bicycle information");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (choice == 0) {
                System.out.println("Thank you for using the Campus Bike-Sharing Service!");
            }
            else if (choice == 1) {
                manager.displayCampus();
            }
            else if (choice == 2) {
                System.out.print("Enter your campus row: ");
                int row = input.nextInt();

                System.out.print("Enter your campus column: ");
                int col = input.nextInt();

                if (row >= 0 && row < 5 && col >= 0 && col < 5) {
                    Bike bike = manager.findNearestBike(row, col);

                    if (bike != null) {
                        System.out.println("Nearest available bicycle:");
                        System.out.println("Bike ID: " + bike.getBikeId());
                        System.out.println("Parking location: (" +
                                           bike.getRow() + "," +
                                           bike.getCol() + ")");
                    }
                    else {
                        System.out.println("No bicycles are currently available.");
                    }
                }
                else {
                    System.out.println("Invalid campus location.");
                }
            }
            else if (choice == 3) {
                System.out.print("Enter bicycle ID: ");
                String bikeId = input.next();

                if (manager.rentBikeById(bikeId)) {
                    System.out.println("Bicycle " + bikeId + " has been rented successfully.");
                }
                else {
                    System.out.println("Bicycle cannot be rented.");
                }
            }
            else if (choice == 4) {
                System.out.print("Enter your campus row: ");
                int row = input.nextInt();

                System.out.print("Enter your campus column: ");
                int col = input.nextInt();

                if (row >= 0 && row < 5 && col >= 0 && col < 5) {
                    Bike bike = manager.findNearestBike(row, col);

                    if (bike != null && manager.rentBikeById(bike.getBikeId())) {
                        System.out.println("Bicycle rented successfully!");
                        System.out.println("Bike ID: " + bike.getBikeId());
                        System.out.println("Parking location: (" + bike.getRow() + "," + bike.getCol() + ")");
                    }
                    else {
                        System.out.println("No bicycles are currently available.");
                    }
                }
                else {
                    System.out.println("Invalid campus location.");
                }
            }
            else if (choice == 5) {
                System.out.print("Enter bicycle ID: ");
                String bikeId = input.next();

                Bike bike = manager.findBikeById(bikeId);
                if (bike != null) {
                    if (!bike.isAvailable()) {
                        bike.returnBike();
                        System.out.println("Bicycle " + bikeId + " has been returned successfully.");
                    }
                    else {
                        System.out.println("Bicycle " + bikeId + " is already available (not rented).");
                    }
                }
                else {
                    System.out.println("Bicycle not found.");
                }
            }
            else if (choice == 6) {
                System.out.print("Enter bicycle ID: ");
                String bikeId = input.next();

                Bike bike = manager.findBikeById(bikeId);
                if (bike != null) {
                    System.out.println(bike);
                }
                else {
                    System.out.println("Bicycle not found.");
                }
            }
            else {
                System.out.println("Invalid menu choice.");
            }

        } while (choice != 0);

        input.close();
    }
}
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Building> buildings = new ArrayList<>();
        int option;

        do {
            System.out.println("\n===== SMART CITY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Hospital");
            System.out.println("2. Add New Cinema");
            System.out.println("3. Add New Apartment");
            System.out.println("4. View All Buildings");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            try {

                switch (option) {
                    case 1:
                        System.out.print("Enter Hospital Name: ");
                        String hName = scanner.nextLine();
                        System.out.print("Enter Hospital Address: ");
                        String hAddress = scanner.nextLine();
                        System.out.print("Enter Number of Floors: ");
                        int hFloors = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Number of Beds: ");
                        int beds = scanner.nextInt();
                        scanner.nextLine();
                        if (CheckDuplicate(buildings, hName)) {
                            throw new InvalidDataException("Hospital name already exist!");
                        } else {
                            Hospital hospital = new Hospital(hName, hAddress, hFloors, BuildingStatus.ACTIVE, beds);
                            buildings.add(hospital);
                            System.out.println("Hospital added successfully!");
                        }
                        break;
                    case 2:
                        System.out.print("Enter Cinema Name: ");
                        String cName = scanner.nextLine();
                        System.out.print("Enter Cinema Address: ");
                        String cAddress = scanner.nextLine();
                        System.out.print("Enter Number of Floors: ");
                        int cFloors = scanner.nextInt();
                        System.out.print("Enter Monthly Revenue: ");
                        double cRevenue = scanner.nextDouble();
                        scanner.nextLine();
                        if (CheckDuplicate(buildings, cName)) {
                            throw new InvalidDataException("Cinema name already exist!");
                        } else {
                            Cinema cinema = new Cinema(cName, cAddress, cFloors, BuildingStatus.ACTIVE, cRevenue);
                            buildings.add(cinema);
                            System.out.println("Cinema added successfully!");
                        }
                        break;
                    case 3:
                        System.out.print("Enter Apartment Name: ");
                        String aName = scanner.nextLine();
                        System.out.print("Enter Apartment Address: ");
                        String aAddress = scanner.nextLine();
                        System.out.print("Enter Number of Floors: ");
                        int aFloors = scanner.nextInt();
                        System.out.print("Enter Monthly Revenue: ");
                        double aRevenue = scanner.nextDouble();
                        scanner.nextLine();
                        if (CheckDuplicate(buildings, aName)) {
                            throw new InvalidDataException("Apartment name already exist!");
                        } else {
                            Apartment apartment = new Apartment(aName, aAddress, aFloors, BuildingStatus.ACTIVE, aRevenue);
                            buildings.add(apartment);
                            System.out.println("Apartment added successfully!");
                        }
                        break;
                    case 4:
                        if (buildings.isEmpty()) {
                            System.out.println("No buildings available.");
                        } else {
                            System.out.println("\n===== ALL BUILDINGS =====");
                            for (Building building : buildings) {
                                building.showBuilding();
                            }
                        }
                        break;
                    case 5:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");

                }
            } catch (InputMismatchException e) {
                System.out.println("[ERROR] Input must be a number!");
                scanner.nextLine();
            } catch (InvalidDataException e) {
                System.out.println("[VALIDATION FAILED] " + e.getMessage());
            }

        } while (option != 5);
        scanner.close();
    }
    public static boolean CheckDuplicate(ArrayList<Building> buildings, String name){
        for (Building b : buildings) {
            if (b.getName().equalsIgnoreCase(name)) {
                return true;
            }

        }
        return false;
    }
}
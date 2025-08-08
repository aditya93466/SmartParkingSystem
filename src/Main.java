import models.*;
import exceptions.*;
import core.ParkingLot;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(10); // 10 slots

        while (true) {
            System.out.println("\n===== Smart Parking Management System =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle");
            System.out.println("3. Show Currently Parked Vehicles");
            System.out.println("4. Admin Report");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter owner name: ");
                        String name = scanner.nextLine();
                        utils.Validator.validateOwnerName(name);

                        System.out.print("Enter vehicle number (format: XX00XX0000): ");
                        String number = scanner.nextLine().toUpperCase();
                        utils.Validator.validateVehicleNumber(number);

                        System.out.print("Enter mobile number (10 digits): ");
                        String mobile = scanner.nextLine();
                        utils.Validator.validateMobileNumber(mobile);

                        System.out.println("Select vehicle type:");
                        System.out.println("1. Two Wheeler");
                        System.out.println("2. Four Wheeler");
                        System.out.println("3. Electric");
                        System.out.print("Choice: ");
                        int type = Integer.parseInt(scanner.nextLine());

                        Vehicle vehicle;
                        switch (type) {
                            case 1:
                                vehicle = new TwoWheeler(name, number, mobile);
                                break;
                            case 2:
                                vehicle = new FourWheeler(name, number, mobile);
                                break;
                            case 3:
                                vehicle = new Electric(name, number, mobile);
                                break;
                            default:
                                System.out.println("Invalid vehicle type!");
                                continue;
                        }

                        lot.parkVehicle(vehicle);

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter vehicle number to unpark: ");
                        String number = scanner.nextLine().toUpperCase();
                        lot.unparkVehicle(number);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    lot.showCurrentlyParkedVehicles();
                    break;

                case 4:
                    lot.generateAdminReport();
                    break;

                case 5:
                    System.out.println("Thank you for using Smart Parking System!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

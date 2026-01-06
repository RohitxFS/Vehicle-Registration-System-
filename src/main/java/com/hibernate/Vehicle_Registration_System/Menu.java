package com.hibernate.Vehicle_Registration_System;

import java.util.Scanner;

import entity.Vehicle;
import repository.VehicleRepo;

public class Menu {

    public void showMenu() {

        Scanner sc = new Scanner(System.in);

        VehicleRepo repo = new VehicleRepo();

        while (true) {
            System.out.println("===============");
            System.out.println("--- WELCOME TO VEHICLE REGISTRATION SYSTEM ---");
            System.out.println("===============");
            System.out.println("1. Add new Vehicle");
            System.out.println("2. Search by model or year");
            System.out.println("3. Update Vehicle Number");
            System.out.println("4. Delete By ID");
            System.out.println("5. Exit ");
            System.out.println("===============");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            // ADD VEHICLE
            case 1:
                System.out.println("--- Please Provide The Following Details ---");
                System.out.print("1) Enter Owner Name: ");
                String ownerName = sc.nextLine();

                System.out.print("2) Enter Vehicle Number: ");
                String vehicleNum = sc.nextLine();

                System.out.print("3) Enter Model: ");
                String model = sc.nextLine();

                System.out.print("4) Enter Registration Year: ");
                int regiYear = Integer.parseInt(sc.nextLine());

                Vehicle v = new Vehicle();
                v.setOwnerName(ownerName);
                v.setVehicleNO(vehicleNum);
                v.setModel(model);
                v.setRegistrationYear(regiYear);

                repo.addVehicle(v);
                System.out.println(":::::: Successfully Added New Vehicle ::::::");
                break;

            // SEARCH VEHICLE (model OR year)
            case 2:
                System.out.println("---- SEARCH VEHICLE ----");

                System.out.print("Enter model (or hit Enter to skip): ");
                String model1 = sc.nextLine();

                System.out.print("Enter year (or 0 to skip): ");
                int year = Integer.parseInt(sc.nextLine());

                repo.searchVehicle(model1, year);

                break;

            // UPDATE VEHICLE NUMBER
            case 3:
                System.out.print("Enter Vehicle ID: ");
                int updateID = Integer.parseInt(sc.nextLine());

                System.out.print("Enter New Vehicle Number: ");
                String newVehicleNo = sc.nextLine();

                repo.updateVehicle(updateID, newVehicleNo);
                break;

            // DELETE VEHICLE
            case 4:
                System.out.print("Enter ID to delete: ");
                int id = Integer.parseInt(sc.nextLine());

                repo.deleteVehicleByID(id);
                break;

            case 5:
                System.out.println("Thanks, exiting...");
                sc.close();
                return;

            default:
                System.out.println("Invalid Option !! Please choose 1-5");
            }
        }
    }
}

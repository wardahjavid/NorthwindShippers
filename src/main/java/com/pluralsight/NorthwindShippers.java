package com.pluralsight;

import com.pluralsight.data.ShippersDataManager;
import com.pluralsight.models.Shipper;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.List;
import java.util.Scanner;

public class NorthwindShippersApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ---------------------
        // DATABASE CONNECTION
        // ---------------------
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("password");

        ShippersDataManager dm = new ShippersDataManager(dataSource);

        System.out.println("=== NORTHWIND SHIPPERS CRUD ===");

        // ---------------------------------------------------------
        // 1. INSERT NEW SHIPPER
        // ---------------------------------------------------------
        System.out.print("\nEnter new shipper name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        int newId = dm.insertShipper(name, phone);
        System.out.println("Created Shipper ID: " + newId);

        // ---------------------------------------------------------
        // 2. DISPLAY ALL SHIPPERS
        // ---------------------------------------------------------
        printShippers(dm.getAllShippers());

        // ---------------------------------------------------------
        // 3. UPDATE PHONE
        // ---------------------------------------------------------
        System.out.print("\nEnter Shipper ID to update: ");
        int idToUpdate = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new phone number: ");
        String newPhone = scanner.nextLine();

        dm.updatePhone(idToUpdate, newPhone);
        System.out.println("Phone updated.");

        printShippers(dm.getAllShippers());

        // ---------------------------------------------------------
        // 4. DELETE A SHIPPER
        // ---------------------------------------------------------
        System.out.print("\nEnter Shipper ID to delete: ");
        int idToDelete = Integer.parseInt(scanner.nextLine());

        dm.deleteShipper(idToDelete);
        System.out.println("Shipper deleted.");

        // ---------------------------------------------------------
        // 5. DISPLAY ALL SHIPPERS
        // ---------------------------------------------------------
        printShippers(dm.getAllShippers());

        System.out.println("\nDone!");
    }

    // Reusable print method
    private static void printShippers(List<Shipper> shippers) {
        System.out.println("\n--- Current Shippers ---");
        for (Shipper s : shippers) {
            System.out.println(s);
        }
    }
}

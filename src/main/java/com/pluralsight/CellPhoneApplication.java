package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        CellPhone cellPhone = new CellPhone();

        getUserInput(reader, cellPhone);
        output(cellPhone);

        reader.close();


    }
    public static void getUserInput(Scanner reader, CellPhone cellPhone) {
        System.out.print("What is the serial number?: ");
        cellPhone.setSerialNumber(reader.nextInt());
        reader.nextLine();
        System.out.print("What model is the phone?: ");
        cellPhone.setModel(reader.nextLine());
        System.out.print("Who is the carrier?: ");
        cellPhone.setCarrier(reader.nextLine());
        System.out.print("What is the phone number?: ");
        cellPhone.setPhoneNumber(reader.nextLine());
        System.out.print("Who is the owner of the phone?: ");
        cellPhone.setOwner(reader.nextLine());
    }

    public static void output(CellPhone cellPhone) {
        System.out.println("\n=== CellPhone Service ===");
        System.out.println("Serial Number: " + cellPhone.getSerialNumber());
        System.out.println("Model: " + cellPhone.getModel());
        System.out.println("Carrier: " + cellPhone.getCarrier());
        System.out.println("Phone Number: " + cellPhone.getPhoneNumber());
        System.out.println("Owner: " + cellPhone.getOwner());
    }
}

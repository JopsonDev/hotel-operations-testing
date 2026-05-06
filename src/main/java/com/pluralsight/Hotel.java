package com.pluralsight;

import java.util.Scanner;

public class Hotel {
    private int bookedSuites;
    private int bookedBasicRooms;
    private String name;
    private int numberOfRooms;
    private int numberOfSuites;

    public Hotel(String name, int numberOfRooms, int bookedBasicRooms, int bookedSuites, int numberOfSuites) {
        this.name = name;
        this.numberOfRooms = numberOfRooms;
        this.bookedBasicRooms = bookedBasicRooms;
        this.bookedSuites = bookedSuites;
        this.numberOfSuites = numberOfSuites;
    }

    public Hotel(String name, int numberOfRooms, int numberOfSuites) {
        this.name = name;
        this.numberOfRooms = numberOfRooms;
        this.numberOfSuites = numberOfSuites;
        this.bookedBasicRooms = 0;
        this.bookedSuites = 0;
    }



    public int getAvaibleSuites(){
        return numberOfSuites - bookedSuites; //pretending half the rooms are suites since no direction to how many rooms are suites vs not
    }

    public int getAvaibleRooms(){
        return numberOfRooms - bookedBasicRooms;
    }

    public boolean bookRoom(Scanner scanner, int numberOfRooms, boolean isSuite) {
        System.out.print("would you like a suite?(Y/N): ");
        if (scanner.nextLine().equalsIgnoreCase("Y")) {
            isSuite = true;
        }
        scanner.nextLine();
        System.out.println("How many rooms?");
        int request = scanner.nextInt();
        scanner.nextLine();

        if (request <= numberOfRooms) {
            if (isSuite) {
                bookedSuites = request;
            } else {
                bookedBasicRooms = request;
            }
            return true;
        } else {
            System.out.println("Not enough rooms available");
            return false;
        }
    }
}

package main;

import service.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BusService busService = new BusService();
        ReservationService rs = new ReservationService();

        while (true) {
            System.out.println("\n==== Bus Reservation System ====");
            System.out.println("1. Add Bus");
            System.out.println("2. View Buses");
            System.out.println("3. Book Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    busService.addBus();
                    break;
                case 2:
                    busService.viewBuses();
                    break;
                case 3:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Bus ID: ");
                    int busId = sc.nextInt();
                    rs.bookTicket(name, busId);
                    break;
                case 4:
                    System.out.print("Enter Passenger ID: ");
                    int id = sc.nextInt();
                    rs.cancelTicket(id);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
package TicketBookingSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService(3); // total seats

        while (true) {
            System.out.println("\n===== Ticket Booking System =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Show Available Seats");
            System.out.println("4. Show Booked Seats");
            System.out.println("5. Show Waiting List");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    service.bookTicket(new User(userId, name));
                    break;

                case 2:
                    System.out.print("Enter Seat Number to cancel: ");
                    service.cancelTicket(sc.nextInt());
                    break;

                case 3:
                    service.showAvailableSeats();
                    break;

                case 4:
                    service.showBookedSeats();
                    break;

                case 5:
                    service.showWaitingList();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
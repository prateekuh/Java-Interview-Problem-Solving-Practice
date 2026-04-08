package TicketBookingSystem;

import java.util.*;

public class BookingService {

    private Map<Integer, Ticket> seats = new HashMap<>();
    private Queue<User> waitingList = new LinkedList<>();

    public BookingService(int totalSeats) {
        for (int i = 1; i <= totalSeats; i++) {
            seats.put(i, new Ticket(i));
        }
    }

    // Book Ticket
    public void bookTicket(User user) {
        for (Ticket ticket : seats.values()) {
            if (!ticket.isBooked()) {
                ticket.book(user);
                System.out.println("✅ Seat booked: " + ticket.getSeatNumber() + " for " + user.getName());
                return;
            }
        }

        // No seats available → waiting list
        waitingList.offer(user);
        System.out.println("📌 No seats available. Added to waiting list: " + user.getName());
    }

    // Cancel Ticket
    public void cancelTicket(int seatNumber) {
        Ticket ticket = seats.get(seatNumber);

        if (ticket == null || !ticket.isBooked()) {
            System.out.println("❌ Invalid or unbooked seat!");
            return;
        }

        System.out.println("❌ Seat cancelled: " + seatNumber + " (User: " + ticket.getUser().getName() + ")");
        ticket.cancel();

        // Assign to waiting list
        if (!waitingList.isEmpty()) {
            User nextUser = waitingList.poll();
            ticket.book(nextUser);
            System.out.println("🔁 Seat reassigned to waiting user: " + nextUser.getName());
        }
    }

    // Show Available Seats
    public void showAvailableSeats() {
        System.out.println("🎟️ Available Seats:");
        seats.values().stream()
                .filter(t -> !t.isBooked())
                .forEach(t -> System.out.println("Seat " + t.getSeatNumber()));
    }

    // Show Booked Seats
    public void showBookedSeats() {
        System.out.println("📌 Booked Seats:");
        seats.values().stream()
                .filter(Ticket::isBooked)
                .forEach(t -> System.out.println("Seat " + t.getSeatNumber() + " → " + t.getUser().getName()));
    }

    // Show Waiting List
    public void showWaitingList() {
        System.out.println("⏳ Waiting List:");
        for (User user : waitingList) {
            System.out.println(user.getName());
        }
    }
}
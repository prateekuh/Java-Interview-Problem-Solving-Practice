package TicketBookingSystem;

public class Ticket {
    private int seatNumber;
    private boolean isBooked;
    private User user;

    public Ticket(int seatNumber) {
        this.seatNumber = seatNumber;
        this.isBooked = false;
        this.user = null;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public User getUser() {
        return user;
    }

    public void book(User user) {
        this.isBooked = true;
        this.user = user;
    }

    public void cancel() {
        this.isBooked = false;
        this.user = null;
    }
}
package model;

import java.time.LocalDate;

public class Booking {
    private Customer customer;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Booking(Customer customer, Room room, LocalDate in, LocalDate out) {
        this.customer = customer;
        this.room = room;
        this.checkIn = in;
        this.checkOut = out;
    }

    public Room getRoom() { return room; }

    public double getTotalBill() {
        int days = checkOut.getDayOfYear() - checkIn.getDayOfYear();
        return room.calculatePrice(days);
    }

    public String getDetails() {
        return customer.getName() + " - Room " + room.getRoomNumber();
    }
}
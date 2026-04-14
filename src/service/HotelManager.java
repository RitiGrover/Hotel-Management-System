package service;

import model.*;
import java.util.*;

public class HotelManager {
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public Booking bookRoom(String name, String phone, int roomNumber, int days) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && r.isAvailable()) {
                Customer c = new Customer(name, phone);
                r.setAvailable(false);

                Booking b = new Booking(c, r,
                        java.time.LocalDate.now(),
                        java.time.LocalDate.now().plusDays(days));

                bookings.add(b);
                return b;
            }
        }
        return null;
    }

    public void checkout(int roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                r.setAvailable(true);
            }
        }
    }
}

package model;

public abstract class Room {
    protected int roomNumber;
    protected double price;
    protected boolean isAvailable = true;

    public Room(int roomNumber, double price) {
        this.roomNumber = roomNumber;
        this.price = price;
    }

    // Getters
    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Setter
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // 🔥 NEW METHOD (for TableView - shows Single/Double/Deluxe)
    public String getType() {
        return this.getClass().getSimpleName().replace("Room", "");
    }

    // Abstract method (Polymorphism)
    public abstract double calculatePrice(int days);
}
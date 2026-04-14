package model;

public class DoubleRoom extends Room {

    public DoubleRoom(int roomNumber) {
        super(roomNumber, 2000);
    }

    @Override
    public double calculatePrice(int days) {
        return price * days;
    }
}
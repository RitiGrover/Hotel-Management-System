package model;

public class SingleRoom extends Room {

    public SingleRoom(int roomNumber) {
        super(roomNumber, 1000);
    }

    @Override
    public double calculatePrice(int days) {
        return price * days;
    }
}
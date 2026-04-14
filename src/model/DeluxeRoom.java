package model;

public class DeluxeRoom extends Room {

    public DeluxeRoom(int roomNumber) {
        super(roomNumber, 3000);
    }

    @Override
    public double calculatePrice(int days) {
        return (price * days) + 500; // extra luxury charge
    }
}

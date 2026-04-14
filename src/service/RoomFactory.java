package service;

import model.*;

public class RoomFactory {

    public static Room createRoom(String type, int roomNumber) {
        switch(type) {
            case "Single": return new SingleRoom(roomNumber);
            case "Double": return new DoubleRoom(roomNumber);
            case "Deluxe": return new DeluxeRoom(roomNumber);
            default: return null;
        }
    }
}

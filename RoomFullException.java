package Assignments;

@SuppressWarnings("serial")
public class RoomFullException extends Exception {
    public RoomFullException(int roomNo) {
        super("Room " + roomNo + " is full");
    }
}
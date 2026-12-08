public class PgRoom {
    int roomNo;
    int capacity;
    int occupied;

    PgRoom(int roomNo, int capacity, int occupied) {
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    void allotBed() {
        if (occupied >= capacity) {
            throw new IllegalStateException("Room " + roomNo + " is full");
        }
        occupied++;
    }
}
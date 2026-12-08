package Assignments;

public class Participant {
    String participantId;
    String name;
    String college;
    String event;
    double fee;

    Participant(String participantId, String name, String college, String event, double fee) {
        this.participantId = participantId;
        this.name = name;
        this.college = college;
        this.event = event;
        this.fee = fee;
    }

    @Override
    public String toString() {
        return participantId + " | " + name + " | " + college + " | Event: " + event + " | Fee: ₹" + fee;
    }
}
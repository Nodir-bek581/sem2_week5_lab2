package Aviation_management;

public class BoardingPass {
    //Private fields
    private String seatNumber;
    private String gate;

    //Constructor
    BoardingPass(String seatNumber, String gate) {
        this.seatNumber = seatNumber;
        this.gate = gate;
    }

    //toString method
    public String toString() {
        return "Seat number: " + seatNumber + ", Gate: " + gate;
    }
}

package Aviation_management;

public class Flight {
    //Private fields
    private String flightID;
    private String destination;
    private BoardingPass boardingPass;

    //Constructor
    Flight (String id, String destination, String seatNumber, String gate) {
        this.flightID = id;
        this.destination = destination;
        boardingPass = new BoardingPass(seatNumber, gate);
    }
}

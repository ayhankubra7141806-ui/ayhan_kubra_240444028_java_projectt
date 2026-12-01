public class BoardingRequest {     //Once a request is created, keep these fields fixed so request data does not get altered by mistake.
    private final int passengerId;
    private final String flightNumber;
    private final long requestTime;

    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }
    // Using "this" to assign parameters to the fields since they have the same names.

    public int Passenger_Id() { // Returns the passenger ID for queue or lookup checks.
        return passengerId;
    }

    public String Flight_Number() {  // Used to get the flight number when checking or listing requests.
        return flightNumber;
    }

    public long Request_Time() {   // Provides the request timestamp to track ordering or waiting time.
        return requestTime;
    }

    public void BoardingRequestInfo(){ //prints all of them separately.
        System.out.println("Passenger ID= "+passengerId);
        System.out.println("Flight Number= "+flightNumber);
        System.out.println("Request Time= "+requestTime);
    }
}


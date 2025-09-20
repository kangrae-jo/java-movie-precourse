package movie.model;

public class Seat {

    private final String seatNumber;

    public Seat(String seatNumber) {
        validate(seatNumber);
        this.seatNumber = seatNumber;
    }

    private void validate(String seatNumber) {
        if (!seatNumber.matches("^[A-Z][0-9]$")) {
            throw new IllegalArgumentException();
        }
    }

    public String getSeatNumber() {
        return seatNumber;
    }
    
}

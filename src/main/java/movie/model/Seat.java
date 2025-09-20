package movie.model;

public class Seat {

    private final String seatNumber;
    private final SeatGrade seatGrade;

    public Seat(String seatNumber, SeatGrade seatGrade) {
        validate(seatNumber);

        this.seatNumber = seatNumber;
        this.seatGrade = seatGrade;
    }

    private void validate(String seatNumber) {
        if (!seatNumber.matches("^[A-Z][0-9]$")) {
            throw new IllegalArgumentException();
        }
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public SeatGrade getSeatGrade() {
        return seatGrade;
    }
}

package movie.model;

import java.time.Duration;
import java.time.LocalTime;

public record Schedule(
        LocalTime startTime,
        LocalTime endTime
) {

    public Schedule {
        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            throw new IllegalArgumentException();
        }
    }

    public void validateRunningTime(Duration runningTime) {
        if (runningTime.compareTo(runningTime()) != 0) {
            throw new IllegalArgumentException();
        }
    }
    
    private Duration runningTime() {
        return Duration.between(startTime, endTime);
    }

}

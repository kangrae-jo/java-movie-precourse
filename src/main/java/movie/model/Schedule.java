package movie.model;

import java.time.Duration;
import java.time.LocalTime;

public record Schedule(
        LocalTime startTime,
        LocalTime endTime
) implements Comparable<Schedule> {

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

    @Override
    public int compareTo(Schedule o) {
        int compare = this.endTime().compareTo(o.endTime());
        if (compare != 0) {
            return compare;
        }
        return this.startTime().compareTo(o.startTime());
    }
}

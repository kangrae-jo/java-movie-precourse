package movie.model;

import java.time.LocalTime;

public class Schedule {

    private final LocalTime startTime;
    private final LocalTime endTime;

    public Schedule(LocalTime startTime, LocalTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

}

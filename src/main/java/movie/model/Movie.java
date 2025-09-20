package movie.model;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Movie {

    private final String title;
    private final Duration runningTime;
    private final List<Schedule> schedules;

    public Movie(String title, Duration runningTime, List<Schedule> schedules) {
        schedules.forEach(schedule -> schedule.validateRunningTime(runningTime));

        this.title = title;
        this.runningTime = runningTime;
        // 방어적 복사
        // 헤더 주소는 바꾸지만
        // 엘리먼트의 주소는 바뀌지 않음
        this.schedules = new ArrayList<>(schedules);
    }

    public List<Schedule> getSchedules() {
        return schedules;
    }

}

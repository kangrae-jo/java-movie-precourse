package movie.model;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Movie {

    private final String title;
    private final Duration runningTime;
    private final List<Schedule> schedules;

    public Movie(String title, Duration runningTime, List<Schedule> schedules) {
        List<Schedule> copyList = new ArrayList<>(schedules);
        copyList.forEach(schedule -> schedule.validateRunningTime(runningTime));
        Collections.sort(copyList);
        validation(copyList);

        this.title = title;
        this.runningTime = runningTime;
        // 방어적 복사
        // 헤더 주소는 바꾸지만
        // 엘리먼트의 주소는 바뀌지 않음
        this.schedules = copyList;
    }

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void validation(List<Schedule> schedules) {
        for (int i = 0; i < schedules.size() - 1; i++) {
            Schedule prev = schedules.get(i);
            Schedule next = schedules.get(i + 1);

            if (prev.endTime().isAfter(next.startTime())) {
                throw new IllegalArgumentException();
            }
        }
    }

    public String getTitle() {
        return title;
    }

    public Duration getRunningTime() {
        return runningTime;
    }
}

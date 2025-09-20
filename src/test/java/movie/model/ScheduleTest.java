package movie.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class ScheduleTest {

    @Test
    void 상영_시간은_시작_시간과_종료_시간이_있다() {
        LocalTime startTime = LocalTime.of(1, 0);
        LocalTime endTime = LocalTime.of(1, 0);

        Schedule schedule = new Schedule(startTime, endTime);

        assertThat(schedule.getStartTime()).isEqualTo(startTime);
        assertThat(schedule.getEndTime()).isEqualTo(endTime);
    }

}

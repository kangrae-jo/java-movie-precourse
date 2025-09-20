package movie.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class ScheduleTest {

    @Test
    void 상영_시간은_시작_시간과_종료_시간이_있다() {
        LocalTime startTime = LocalTime.of(1, 0);
        LocalTime endTime = LocalTime.of(2, 0);

        Schedule schedule = new Schedule(startTime, endTime);

        assertThat(schedule.getStartTime()).isEqualTo(startTime);
        assertThat(schedule.getEndTime()).isEqualTo(endTime);
    }

    @Test
    void 시작_시간은_종료_시간보다_전이_아니면_예외가_발생한다() {
        LocalTime startTime = LocalTime.of(1, 0);
        LocalTime endTime = LocalTime.of(0, 59);

        assertThatThrownBy(() -> new Schedule(startTime, endTime))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시작_시간과_종료_시간이_같으면_예외가_발생한다() {
        LocalTime startTime = LocalTime.of(1, 0);
        LocalTime endTime = LocalTime.of(1, 0);

        assertThatThrownBy(() -> new Schedule(startTime, endTime))
                .isInstanceOf(IllegalArgumentException.class);
    }

}

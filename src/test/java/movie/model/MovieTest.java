package movie.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MovieTest {

    @Test
    void 영화는_상영_시간을_가질_수_있다() {
        Schedule schedule = new Schedule(
                LocalTime.of(1, 0),
                LocalTime.of(3, 0)
        );

        Movie movie = new Movie("F1", Duration.ofMinutes(120), List.of(schedule));
        assertThat(movie.getSchedules()).contains(schedule);
    }

    @Test
    void test1() {
        Schedule schedule1 = new Schedule(LocalTime.of(1, 0), LocalTime.of(3, 0));
        Schedule schedule2 = new Schedule(LocalTime.of(1, 0), LocalTime.of(3, 0));

        assertThat(schedule1).isEqualTo(schedule2);

        // schedule의 hashCode, equals를 재정의하거나
        // record class로 변경하면 위 테스트는 값을 비교하게 되어 통과한다.
    }

    @ValueSource(ints = {1, 119, 121, 200})
    @ParameterizedTest
    void 영화의_상영_시간과_상영_시간표의_상영_시간이_다르면_예외가_발생한다(int runningTime) {
        Schedule schedule = new Schedule(
                LocalTime.of(1, 0),
                LocalTime.of(3, 0)
        );

        assertThatThrownBy(() -> new Movie("F1", Duration.ofMinutes(runningTime), List.of(schedule)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 영화의_상영_시간은_겹칠_수_없다() {
        Schedule schedule1 = new Schedule(
                LocalTime.of(1, 0),
                LocalTime.of(3, 0)
        );
        Schedule schedule2 = new Schedule(
                LocalTime.of(2, 0),
                LocalTime.of(4, 0)
        );

        assertThatThrownBy(
                () -> new Movie("F1", Duration.ofMinutes(120), List.of(schedule1, schedule2)))
                .isInstanceOf(IllegalArgumentException.class);
    }

}

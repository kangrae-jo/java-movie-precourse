package movie.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class SeatTest {

    @Test
    void 올바른_형태의_좌석이_아니면_오류를_발생시킨다() {
        assertThatThrownBy(() -> new Seat("aa"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
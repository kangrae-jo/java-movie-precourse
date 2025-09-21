package movie.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class SeatTest {

    @Test
    void 올바른_형태의_좌석을_생성할_수_있다() {
        String seatNumber = "A1";
        Seat seat = new Seat(seatNumber, SeatGrade.S);
        assertThat(seat.getSeatNumber()).isEqualTo(seatNumber);
        assertThat(seat.getSeatGrade()).isEqualTo(SeatGrade.S);
    }

    @ValueSource(strings = {"aa", "A100", "a1", "a-", "00"})
    @ParameterizedTest
    void 올바른_형태의_좌석이_아니면_오류를_발생시킨다(String seatNumber) {
        assertThatThrownBy(() -> new Seat(seatNumber, SeatGrade.S))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
package movie;

import jakarta.annotation.PostConstruct;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import movie.model.Movie;
import movie.model.Schedule;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {

    private final Map<Long, Movie> movies = new HashMap<>();

    @PostConstruct
    void init() {
        Screen screen1 = new Screen(101,
                LocalDateTime.of(2025, 9, 20, 13, 30, 0),
                LocalDateTime.of(2025, 9, 20, 16, 19, 0)
        );
        Screen screen2 = new Screen(102,
                LocalDateTime.of(2025, 9, 20, 18, 0, 0),
                LocalDateTime.of(2025, 9, 20, 20, 49, 0)
        );

        Screen screen3 = new Screen(201,
                LocalDateTime.of(2025, 9, 20, 10, 0, 0),
                LocalDateTime.of(2025, 9, 20, 13, 0, 0)
        );

        Movie movie1 = new Movie("인터스텔라", Duration.ofMinutes(169), List.of(screen1.toSchedule(), screen2.toSchedule()));
        Movie movie2 = new Movie("오펜하이머", Duration.ofMinutes(180), List.of(screen3.toSchedule()));

        movies.putAll(Map.of(1L, movie1, 2L, movie2));
    }

    @GetMapping("/api/movies")
    public List<MovieDto> getmovies() {
        List<MovieDto> result = new ArrayList<>();
        for (Entry<Long, Movie> entries : movies.entrySet()) {
            result.add(MovieDto.from(entries.getKey(), entries.getValue()));
        }
        return result;
    }


    record MovieDto(long id, String title, int runningTimeMinutes, List<Screen> screenings) {
        public static MovieDto from(Long movieId, Movie movie) {
            List<Screen> screenList = movie.getSchedules().stream()
                    .map(schedule -> new Screen(1L,
                            LocalDate.now().atTime(schedule.startTime()),
                            LocalDate.now().atTime(schedule.startTime())))
                    .toList();
            return new MovieDto(movieId, movie.getTitle(), (int) movie.getRunningTime().toMinutes(), screenList);
        }
    }

    record Screen(long id, LocalDateTime startAt, LocalDateTime endAt) {
        public Schedule toSchedule() {
            return new Schedule(
                    this.startAt.toLocalTime(),
                    this.endAt.toLocalTime()
            );
        }
    }

}

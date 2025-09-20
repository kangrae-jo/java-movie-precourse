# java-movie-precourse

- [x] 상영 시간은 시작 시간과 종료 시간이 있다.
- [x] 시작 시간은 종료 시간보다 전이다.

- [x] 영화는 상영 시간을 가질 수 있다.
    - `Movie`는 여러`Schedule`을 가질 수 있다.
- [x] 영화의 상영 시간과 상영 시간표의 상영 시간이 다르면 예외가 발생한다.
    - 영화의 `runningTime`과 `Schedule`의 `duration`이 다르면 예외가 발생한다.
- [x] 영화의 상영 시간은 겹칠 수 없다.
    - `Movie`의 `Schedule`시간은 겹칠 수 없다.


- tips!
  예외 케이스를 생각하면 기능이 명확할 수 있다.
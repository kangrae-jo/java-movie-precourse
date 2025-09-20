package movie;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Greeting hello(@RequestParam(name = "name") String name) {
        return new Greeting(1L, name);
    }

    record Greeting(long id, String name) {
    }

}

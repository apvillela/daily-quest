package ads.pbe.dailyquest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DailyQuestApplication {

    public static void main(String[] args) {
        SpringApplication.run(DailyQuestApplication.class, args);
    }

    @RestController
    class HealthCheckController {
        @GetMapping("/health")
        public String health() {
            return "check";
        }
    }
}

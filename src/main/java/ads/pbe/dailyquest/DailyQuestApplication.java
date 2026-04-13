package ads.pbe.dailyquest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class DailyQuestApplication {

    public static void main(String[] args) {
        SpringApplication.run(DailyQuestApplication.class, args);
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("*").allowedMethods("*");
            }
        };
    }

    @RestController
    class HealthCheckController {
        @GetMapping("/health")
        public String health() {
            return "check";
        }
    }

    //Endpoints que a aplicação deve ter: post contexto, post tarefa, post usuário, get tarefa
    // patch tarefa(pronta), get pontuação-contexto, get pontuação-all, get-classificação

    // qual arquitetura quero escolher para separar as responsabilidades e obter mais legibilidade?
    //arquitetura Service, Repository DTO and Controller? DTO Cria o "Molde" do usuário. Service os métodos que o usuario possui, controller os endpoints e application inicia apenas?
}

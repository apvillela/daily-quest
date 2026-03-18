package ads.pbe.dailyquest.dtos;

import jakarta.validation.constraints.NotBlank;

public record UserInput(@NotBlank String username){}

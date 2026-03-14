package ads.pbe.dailyquest.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ContextoInput(@NotBlank String nome,@NotNull Boolean isIndividual){}



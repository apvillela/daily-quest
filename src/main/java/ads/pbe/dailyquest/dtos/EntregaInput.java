package ads.pbe.dailyquest.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EntregaInput(
        @NotBlank String username,
        @NotNull Long questId,
        @NotNull Boolean completada
) {}

package ads.pbe.dailyquest.dtos;

import ads.pbe.dailyquest.enums.NivelQuest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record QuestInput(
        @NotBlank String descricao,
        @NotNull NivelQuest nivel,
        @NotNull Boolean isExclusiva,
        @NotNull String contextoNome
) {}

package ads.pbe.dailyquest.dtos;

import ads.pbe.dailyquest.enums.Avaliacao;

public record QuestAvaliadaOutput(
        Long questId,
        String questDescricao,
        String username,
        Avaliacao avaliacao
) {}

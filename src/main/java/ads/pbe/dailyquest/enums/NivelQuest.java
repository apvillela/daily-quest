package ads.pbe.dailyquest.enums;

import lombok.Getter;

@Getter
public enum NivelQuest {
    FACIL(100),
    MEDIO(200),
    DIFICIL(300);

    private final int pontos;

    NivelQuest(int pontos) {
        this.pontos = pontos;
    }
}

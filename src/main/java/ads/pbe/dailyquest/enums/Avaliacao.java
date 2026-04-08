package ads.pbe.dailyquest.enums;

import lombok.Getter;

@Getter
public enum Avaliacao {
    ZERO(0),
    UM(1),
    DOIS(2),
    TRES(3),
    QUATRO(4),
    CINCO(5);

    private final int pontos;

    Avaliacao(int pontos) {
        this.pontos = pontos;
    }
}

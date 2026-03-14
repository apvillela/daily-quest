package ads.pbe.dailyquest.entity;

import ads.pbe.dailyquest.enums.NivelQuest;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "usuarios")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelQuest nivel = NivelQuest.FACIL;

    @Column(nullable = false)
    private int sequenciaCompletadas = 0;

    @Column(nullable = false)
    private int sequenciaNaoCumpridas = 0;

    public void registrarQuestCompletada() {
        sequenciaCompletadas++;
        sequenciaNaoCumpridas = 0;
        if (sequenciaCompletadas >= 5) {
            subirNivel();
            sequenciaCompletadas = 0;
        }
    }

    public void registrarQuestNaoCumprida() {
        sequenciaNaoCumpridas++;
        sequenciaCompletadas = 0;
        if (sequenciaNaoCumpridas >= 3) {
            descerNivel();
            sequenciaNaoCumpridas = 0;
        }
    }

    private void subirNivel() {
        switch (nivel) {
            case FACIL -> nivel = NivelQuest.MEDIO;
            case MEDIO -> nivel = NivelQuest.DIFICIL;
            case DIFICIL -> {}
        }
    }

    private void descerNivel() {
        switch (nivel) {
            case DIFICIL -> nivel = NivelQuest.MEDIO;
            case MEDIO -> nivel = NivelQuest.FACIL;
            case FACIL -> {}
        }
    }
}

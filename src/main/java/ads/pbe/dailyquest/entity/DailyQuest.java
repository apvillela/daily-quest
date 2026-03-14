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
@Table(name = "quests")
public class DailyQuest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelQuest nivel;

    @Column(nullable = false)
    private Boolean isExclusiva;

    @ManyToOne
    @JoinColumn(name = "contexto_id", nullable = false)
    private Contexto contexto;
}

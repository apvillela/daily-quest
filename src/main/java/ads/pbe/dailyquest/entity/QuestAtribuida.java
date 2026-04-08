package ads.pbe.dailyquest.entity;

import ads.pbe.dailyquest.enums.Avaliacao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "quests_atribuidas")
public class QuestAtribuida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "quest_id", nullable = false)
    private DailyQuest quest;

    private Boolean completada;

    @Enumerated(EnumType.ORDINAL)
    @Column
    private Avaliacao avaliacao;
}

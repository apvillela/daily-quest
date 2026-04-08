package ads.pbe.dailyquest.repositories;

import ads.pbe.dailyquest.entity.DailyQuest;
import ads.pbe.dailyquest.entity.QuestAtribuida;
import ads.pbe.dailyquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface QuestAtribuidaRepository extends JpaRepository<QuestAtribuida, Long> {
    boolean existsByQuestAndCompletadaTrue(DailyQuest quest);
    Optional<QuestAtribuida> findFirstByUserAndQuestAndCompletadaIsNull(User user, DailyQuest quest);
    List<QuestAtribuida> findByCompletadaTrueOrderByAvaliacaoDesc();
}

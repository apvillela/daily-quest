package ads.pbe.dailyquest.repositories;

import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.entity.DailyQuest;
import ads.pbe.dailyquest.enums.NivelQuest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestRepository extends JpaRepository<DailyQuest, Long> {
    List<DailyQuest> findByNivelAndContexto(NivelQuest nivel, Contexto contexto);
}

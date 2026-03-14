package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.dtos.QuestInput;
import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.entity.DailyQuest;
import ads.pbe.dailyquest.entity.User;
import ads.pbe.dailyquest.repositories.ContextoRepository;
import ads.pbe.dailyquest.repositories.QuestRepository;
import ads.pbe.dailyquest.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class QuestService {

    @Autowired
    private QuestRepository questRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContextoRepository contextoRepository;

    public DailyQuest getDailyQuest(String username, String contextoNome) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Contexto contexto = contextoRepository.findByNome(contextoNome)
                .orElseThrow(() -> new RuntimeException("Contexto não encontrado"));

        List<DailyQuest> quests = questRepository.findByNivelAndContexto(user.getNivel(), contexto);

        if (quests.isEmpty()) {
            throw new RuntimeException("Nenhuma quest disponível para este nível e contexto");
        }

        Random random = new Random();
        return quests.get(random.nextInt(quests.size()));
    }

    public void criarQuest(QuestInput input) {
        Contexto contexto = contextoRepository.findByNome(input.contextoNome())
                .orElseThrow(() -> new RuntimeException("Contexto não encontrado"));

        DailyQuest quest = new DailyQuest();
        quest.setDescricao(input.descricao());
        quest.setNivel(input.nivel());
        quest.setIsExclusiva(input.isExclusiva());
        quest.setContexto(contexto);
        questRepository.save(quest);
    }
}

package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.dtos.EntregaInput;
import ads.pbe.dailyquest.dtos.QuestInput;
import ads.pbe.dailyquest.entity.*;
import ads.pbe.dailyquest.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class QuestService {

    @Autowired
    private QuestRepository questRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContextoRepository contextoRepository;

    @Autowired
    private QuestAtribuidaRepository questAtribuidaRepository;

    @Autowired
    private PontuacaoContextoRepository pontuacaoContextoRepository;

    public DailyQuest getDailyQuest(String username, String contextoNome) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Contexto contexto = contextoRepository.findByNome(contextoNome)
                .orElseThrow(() -> new RuntimeException("Contexto não encontrado"));

        List<DailyQuest> quests = questRepository.findByNivelAndContexto(user.getNivel(), contexto);

        quests.removeIf(quest ->
                quest.getIsExclusiva() && questAtribuidaRepository.existsByQuestAndCompletadaTrue(quest)
        );

        if (quests.isEmpty()) {
            throw new RuntimeException("Nenhuma quest disponível para este nível e contexto");
        }

        Random random = new Random();
        DailyQuest questEscolhida = quests.get(random.nextInt(quests.size()));

        QuestAtribuida atribuicao = new QuestAtribuida();
        atribuicao.setUser(user);
        atribuicao.setQuest(questEscolhida);
        questAtribuidaRepository.save(atribuicao);

        return questEscolhida;
    }

    public void entregarQuest(EntregaInput input) {
        User user = userRepository.findByUsername(input.username())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        DailyQuest quest = questRepository.findById(input.questId())
                .orElseThrow(() -> new RuntimeException("Quest não encontrada"));

        QuestAtribuida atribuicao = questAtribuidaRepository.findFirstByUserAndQuestAndCompletadaIsNull(user, quest)
                .orElseThrow(() -> new RuntimeException("Quest não foi atribuída a este usuário"));

        if (atribuicao.getCompletada() != null) {
            throw new RuntimeException("Quest já foi entregue");
        }

        atribuicao.setCompletada(input.completada());
        atribuicao.setAvaliacao(input.avaliacao());
        questAtribuidaRepository.save(atribuicao);

        if (input.completada()) {
            user.registrarQuestCompletada();

            // soma pontos no contexto
            Contexto contexto = quest.getContexto();
            Optional<PontuacaoContexto> opcional = pontuacaoContextoRepository
                    .findByUserAndContexto(user, contexto);

            PontuacaoContexto pontuacao;
            if (opcional.isPresent()) {
                pontuacao = opcional.get();
            } else {
                pontuacao = new PontuacaoContexto();
                pontuacao.setUser(user);
                pontuacao.setContexto(contexto);
            }
            pontuacao.setPontos(pontuacao.getPontos() + quest.getNivel().getPontos());
            pontuacaoContextoRepository.save(pontuacao);
        } else {
            user.registrarQuestNaoCumprida();
        }

        userRepository.save(user);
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

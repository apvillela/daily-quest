package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.dtos.QuestAvaliadaOutput;
import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.entity.PontuacaoContexto;
import ads.pbe.dailyquest.entity.QuestAtribuida;
import ads.pbe.dailyquest.repositories.ContextoRepository;
import ads.pbe.dailyquest.repositories.PontuacaoContextoRepository;
import ads.pbe.dailyquest.repositories.QuestAtribuidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RankingService {

    @Autowired
    private PontuacaoContextoRepository pontuacaoContextoRepository;

    @Autowired
    private ContextoRepository contextoRepository;

    @Autowired
    private QuestAtribuidaRepository questAtribuidaRepository;

    public List<PontuacaoContexto> obterClassificacao(String contextoNome) {
        Contexto contexto = contextoRepository.findByNome(contextoNome)
                .orElseThrow(() -> new RuntimeException("Contexto não encontrado"));

        if (contexto.getIsIndividual()) {
            throw new RuntimeException("Contextos individuais não possuem ranking");
        }

        return pontuacaoContextoRepository.findByContextoOrderByPontosDesc(contexto);
    }

    public List<QuestAvaliadaOutput> obterMelhoresAvaliadas(int numeroDeQuests) {
        List<QuestAtribuida> atribuidas = questAtribuidaRepository
                .findByCompletadaTrueOrderByAvaliacaoDesc();

        List<QuestAvaliadaOutput> resultado = new ArrayList<>();
        for (QuestAtribuida qa : atribuidas) {
            if (resultado.size() >= numeroDeQuests) break;
            resultado.add(new QuestAvaliadaOutput(
                    qa.getQuest().getId(),
                    qa.getQuest().getDescricao(),
                    qa.getUser().getUsername(),
                    qa.getAvaliacao()
            ));
        }
        return resultado;
    }
}

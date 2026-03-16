package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.entity.PontuacaoContexto;
import ads.pbe.dailyquest.repositories.ContextoRepository;
import ads.pbe.dailyquest.repositories.PontuacaoContextoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RankingService {

    @Autowired
    private PontuacaoContextoRepository pontuacaoContextoRepository;

    @Autowired
    private ContextoRepository contextoRepository;

    public List<PontuacaoContexto> obterClassificacao(String contextoNome) {
        Contexto contexto = contextoRepository.findByNome(contextoNome)
                .orElseThrow(() -> new RuntimeException("Contexto não encontrado"));

        if (contexto.getIsIndividual()) {
            throw new RuntimeException("Contextos individuais não possuem ranking");
        }

        return pontuacaoContextoRepository.findByContextoOrderByPontosDesc(contexto);
    }
}

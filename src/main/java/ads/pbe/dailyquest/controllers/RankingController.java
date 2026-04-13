package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.QuestAvaliadaOutput;
import ads.pbe.dailyquest.entity.PontuacaoContexto;
import ads.pbe.dailyquest.services.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ranking")
public class RankingController {

    @Autowired
    private RankingService rankingService;

    @GetMapping("{contextoNome}")
    public List<PontuacaoContexto> obterClassificacao(@PathVariable String contextoNome) {
        return rankingService.obterClassificacao(contextoNome);
    }

    @GetMapping("/melhores-avaliadas/{n}")
    public List<QuestAvaliadaOutput> obterMelhoresAvaliadas(@PathVariable("n") int numeroDeQuests) {
        return rankingService.obterMelhoresAvaliadas(numeroDeQuests);
    }
}

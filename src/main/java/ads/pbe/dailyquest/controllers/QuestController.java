package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.EntregaInput;
import ads.pbe.dailyquest.dtos.QuestInput;
import ads.pbe.dailyquest.entity.DailyQuest;
import ads.pbe.dailyquest.repositories.QuestRepository;
import ads.pbe.dailyquest.services.QuestService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quest")
public class QuestController {

    @Autowired
    private QuestService questService;

    @Autowired
    private QuestRepository questRepository;

    @PostMapping("criar-quest")
    public String criarQuest(@Valid @RequestBody QuestInput input) {
        questService.criarQuest(input);
        return "Quest criada com sucesso";
    }

    @GetMapping("{username}/get-daily-quest/{contextoNome}")
    public DailyQuest getDailyQuest(@PathVariable String username, @PathVariable String contextoNome) {
        return questService.getDailyQuest(username, contextoNome);
    }

    @GetMapping("get-all-quests")
    public List<DailyQuest> getAllQuests() {
        return questRepository.findAll();
    }

    @PatchMapping("entregar-quest")
    public String entregarQuest(@Valid @RequestBody EntregaInput input) {
        questService.entregarQuest(input);
        return "Quest entregue com sucesso";
    }
}

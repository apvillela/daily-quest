package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.QuestInput;
import ads.pbe.dailyquest.entity.DailyQuest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("quest")
public class QuestController {

    @PostMapping("criar-quest")
    public String criarQuest(@RequestBody QuestInput input){
        //TODO: metodos que criam a quest real e mandam pro banco de dados (será um método do service que dentro faz a mão do repo)
        return "Quest criada com sucesso:";
    }
    @GetMapping("{username}/get-daily-quest")
    public DailyQuest getDailyQuest(@PathVariable String username){
//        User user = userRepository.findByUsername(username);
//        return questService.getQuestsByLevel(user.getLevel());
        return new DailyQuest();
    }

}

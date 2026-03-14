package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.entity.DailyQuest;
import org.springframework.web.bind.annotation.*;

@RestController
public class QuestController {

    @GetMapping("{username}/get-daily-quest")
    public DailyQuest getDailyQuest(@PathVariable String username){
//        User user = userRepository.findByUsername(username);
//        return questService.getQuestsByLevel(user.getLevel());
        return new DailyQuest();
    }

}

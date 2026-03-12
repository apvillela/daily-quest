package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.entity.DailyQuest;
import ads.pbe.dailyquest.entity.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuestController {

    @GetMapping("/user/{username}/daily-quest")
    public DailyQuest getDailyQuest(@PathVariable String username){
        User user = userRepository.findByUsername(username);
        return questService.getQuestsByLevel(user.getLevel());

    }
}

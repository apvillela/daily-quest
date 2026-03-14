package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.dtos.UserInput;
import ads.pbe.dailyquest.entity.User;
import ads.pbe.dailyquest.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public void createUser(UserInput userInput) {
        if (userRepository.existsByUsername(userInput.username())) {
            throw new RuntimeException("Esse username já existe");
        }

        User user = new User(); //todo preciso criar outros trem tipo pontuacao
        user.setUsername(userInput.username());
        userRepository.save(user);
    }
}

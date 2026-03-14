package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.UserInput;
import ads.pbe.dailyquest.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("criar-usuario")
    public String criarUser(@RequestBody UserInput input){
        userService.createUser(input);
        //todo adicionar outros campos importantes no futuro
        return "contexto criado com sucesso";
    }
}
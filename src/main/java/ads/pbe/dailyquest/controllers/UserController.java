package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.UserInput;
import ads.pbe.dailyquest.entity.PontuacaoContexto;
import ads.pbe.dailyquest.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("criar-usuario")
    public String criarUser(@Valid @RequestBody UserInput input) {
        userService.createUser(input);
        return "Usuário criado com sucesso";
    }

    @GetMapping("{username}/pontuacao/{contextoNome}")
    public PontuacaoContexto obterPontuacaoContexto(@PathVariable String username, @PathVariable String contextoNome) {
        return userService.obterPontuacaoContexto(username, contextoNome);
    }

    @GetMapping("{username}/pontuacao")
    public List<PontuacaoContexto> obterTodasPontuacoes(@PathVariable String username) {
        return userService.obterTodasPontuacoes(username);
    }
}

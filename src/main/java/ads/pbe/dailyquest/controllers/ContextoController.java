package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.ContextoInput;
import ads.pbe.dailyquest.services.ContextoService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contexto")
public class ContextoController {

    @Autowired
    private ContextoService contextoService;

    @PostMapping("criar-contexto")
    public String criarContexto(@Valid @RequestBody ContextoInput input) {
        contextoService.criarContexto(input);
        return "Contexto criado com sucesso";
    }
}

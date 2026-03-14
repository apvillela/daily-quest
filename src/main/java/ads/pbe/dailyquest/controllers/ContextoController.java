package ads.pbe.dailyquest.controllers;

import ads.pbe.dailyquest.dtos.ContextoInput;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contexto")
public class ContextoController {

    @PostMapping("criar-contexto")
    public String criarContexto(@RequestBody ContextoInput input){
        //TODO: metodos que criam o contexto real e mandam pro banco de dados (será um método do service que dentro faz a mão do repo)
    return "contexto criado com sucesso";
    }
}

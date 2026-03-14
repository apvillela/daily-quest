package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.dtos.ContextoInput;
import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.repositories.ContextoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContextoService {

    @Autowired
    private ContextoRepository contextoRepository;

    public void criarContexto(ContextoInput input) {
        if (contextoRepository.existsByNome(input.nome())) {
            throw new RuntimeException("Esse contexto já existe");
        }

        Contexto contexto = new Contexto();
        contexto.setNome(input.nome());
        contexto.setIsIndividual(input.isIndividual());
        contextoRepository.save(contexto); //todo adicionar rnanking mais pra frente
    }
}

package ads.pbe.dailyquest.services;

import ads.pbe.dailyquest.dtos.UserInput;
import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.entity.PontuacaoContexto;
import ads.pbe.dailyquest.entity.User;
import ads.pbe.dailyquest.repositories.ContextoRepository;
import ads.pbe.dailyquest.repositories.PontuacaoContextoRepository;
import ads.pbe.dailyquest.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PontuacaoContextoRepository pontuacaoContextoRepository;

    @Autowired
    private ContextoRepository contextoRepository;

    public void createUser(UserInput userInput) {
        if (userRepository.existsByUsername(userInput.username())) {
            throw new RuntimeException("Esse username já existe");
        }

        User user = new User();
        user.setUsername(userInput.username());
        userRepository.save(user);
    }

    public PontuacaoContexto obterPontuacaoContexto(String username, String contextoNome) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Contexto contexto = contextoRepository.findByNome(contextoNome)
                .orElseThrow(() -> new RuntimeException("Contexto não encontrado"));

        return pontuacaoContextoRepository.findByUserAndContexto(user, contexto)
                .orElseThrow(() -> new RuntimeException("Usuário não possui pontuação neste contexto"));
    }

    public List<PontuacaoContexto> obterTodasPontuacoes(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        return pontuacaoContextoRepository.findByUser(user);
    }
}

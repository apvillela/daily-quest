package ads.pbe.dailyquest.repositories;

import ads.pbe.dailyquest.entity.Contexto;
import ads.pbe.dailyquest.entity.PontuacaoContexto;
import ads.pbe.dailyquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PontuacaoContextoRepository extends JpaRepository<PontuacaoContexto, Long> {
    Optional<PontuacaoContexto> findByUserAndContexto(User user, Contexto contexto);
    List<PontuacaoContexto> findByUser(User user);
    List<PontuacaoContexto> findByContextoOrderByPontosDesc(Contexto contexto);
}

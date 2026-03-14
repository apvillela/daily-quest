package ads.pbe.dailyquest.repositories;

import ads.pbe.dailyquest.entity.Contexto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContextoRepository extends JpaRepository<Contexto, Long> {
    boolean existsByNome(String nome);
    Optional<Contexto> findByNome(String nome);
}

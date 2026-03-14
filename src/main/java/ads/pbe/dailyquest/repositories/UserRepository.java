package ads.pbe.dailyquest.repositories;

import ads.pbe.dailyquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
}

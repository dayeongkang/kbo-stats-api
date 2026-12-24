package kbo.player;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface PlayerRepository extends JpaRepository<Player, Long> {
    List<Player> findByTeamId(Long teamId);
    List<Player> findByNameContaining(String name);
    Optional<Player> findByNameAndTeamId(String name, Long teamId);
}

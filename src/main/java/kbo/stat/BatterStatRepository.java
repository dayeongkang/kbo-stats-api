package kbo.stat;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BatterStatRepository extends JpaRepository<BatterStat, Long> {
    List<BatterStat> findByPlayerId(Long playerId);
    List<BatterStat> findTop10BySeasonOrderByHomeRunsDesc(Integer season);
    boolean existsBySeason(Integer season);
    boolean existsByPlayerId(Long playerId);
}

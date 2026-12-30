package kbo.stat;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PitcherStatRepository extends JpaRepository<PitcherStat, Long> {
    List<PitcherStat> findByPlayerId(Long playerId);
    List<PitcherStat> findTop10BySeasonOrderByStrikeoutsDesc(Integer season);
    boolean existsByPlayerId(Long playerId);
}
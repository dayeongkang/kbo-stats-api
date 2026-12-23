package kbo.stat;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/rankings")
@RequiredArgsConstructor

public class RankingController {
    private final BatterStatRepository batterStatRepository;
    private final PitcherStatRepository pitcherStatRepository;

    @GetMapping("/home-runs")
    public List<HomeRunRankingResponse> getHomeRunRanking(@RequestParam Integer season) {
        return batterStatRepository.findTop10BySeasonOrderByHomeRunsDesc(season).stream()
                .map(HomeRunRankingResponse::from)
                .toList();
    }
    @GetMapping("/strikeouts")
    public List<StrikeoutRankingResponse> getStrikeoutRanking(@RequestParam Integer season) {
        return pitcherStatRepository.findTop10BySeasonOrderByStrikeoutsDesc(season).stream()
                .map(StrikeoutRankingResponse::from)
                .toList();
    }
}

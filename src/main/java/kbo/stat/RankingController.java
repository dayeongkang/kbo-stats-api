package kbo.stat;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/rankings")
@RequiredArgsConstructor

public class RankingController {
    private final BatterStatRepository batterStatRepository;

    @GetMapping("/home-runs")
    public List<HomeRunRankingResponse> getHomeRunRanking(@RequestParam Integer season) {
        return batterStatRepository.findTop10BySeasonOrderByHomeRunsDesc(season).stream()
                .map(HomeRunRankingResponse::from)
                .toList();
    }
}

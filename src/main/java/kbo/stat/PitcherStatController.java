package kbo.stat;

import kbo.player.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/players/{playerId}/pitcher-stats")
@RequiredArgsConstructor
public class PitcherStatController {

    private final PitcherStatRepository pitcherStatRepository;
    private final PlayerRepository playerRepository;

    @GetMapping
    public List<PitcherStatResponse> getPitcherStats(@PathVariable("playerId") Long playerId) {
        if (!playerRepository.existsById(playerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "선수를 찾을 수 없습니다.");
        }
        return pitcherStatRepository.findByPlayerId(playerId).stream()
                .map(PitcherStatResponse::from)
                .toList();
    }
}
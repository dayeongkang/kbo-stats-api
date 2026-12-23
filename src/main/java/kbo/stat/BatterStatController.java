package kbo.stat;

import kbo.player.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@RestController
@RequestMapping("/api/players/{playerId}/batter-stats")
@RequiredArgsConstructor

public class BatterStatController {

    private final BatterStatRepository batterStatRepository;
    private final PlayerRepository playerRepository;

    @GetMapping
    public List<BatterStatResponse> getBatterStats(@PathVariable Long playerId) {
        if(!playerRepository.existsById(playerId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "선수를 찾을 수 없습니다."
            );
        }
        return batterStatRepository.findByPlayerId(playerId).stream()
                .map(BatterStatResponse::from)
                .toList();
    }
}

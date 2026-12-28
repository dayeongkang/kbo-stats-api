package kbo.player;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import kbo.team.Team;
import kbo.team.TeamRepository;
import kbo.team.TeamResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor

public class PlayerController {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    @GetMapping
    public List<PlayerResponse> getPlayers(
            @RequestParam(required = false) Long teamId,
            @RequestParam(required = false) String name) {

        List<Player> players;

        if (name != null && !name.isBlank()) {
            players = playerRepository.findByNameContaining(name);
        } else if (teamId != null) {
            players = playerRepository.findByTeamId(teamId);
        } else {
            players = playerRepository.findAll();
        }

        return players.stream()
                .map(PlayerResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public PlayerResponse getPlayer(@PathVariable Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "구단을 찾을 수 없습니다."));
        return PlayerResponse.from(player);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlayerResponse createPlayer(@Valid @RequestBody PlayerCreateRequest request) {

        Team team = teamRepository.findById(request.teamId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "구단을 찾을 수 없습니다."));
        Player player = new Player(
                request.name(),
                request.position(),
                request.birthDate(),
                request.backNumber(),
                team);
        return PlayerResponse.from(playerRepository.save(player));
    }
    @PutMapping("/{id}")
    @Transactional
    public PlayerResponse updatePlayer(@PathVariable Long id,
                                       @Valid @RequestBody PlayerUpdateRequest request) {
        Player player = playerRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "선수를 찾을 수 없습니다."));
        Team team = teamRepository.findById(request.teamId())
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "구단을 찾을 수 없습니다."));

        player.update(request.name(), request.position(), request.birthDate(), request.backNumber(), team);

        return PlayerResponse.from(player);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)

    public void deletePlayer(@PathVariable Long id) {
        if(!playerRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "선수를 찾을 수 없습니다.");

        }
        playerRepository.deleteById(id);
    }
}


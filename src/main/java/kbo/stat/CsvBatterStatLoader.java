package kbo.stat;

import kbo.player.Player;
import kbo.player.PlayerRepository;
import kbo.team.Team;
import kbo.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
@Order(4)
@RequiredArgsConstructor

public class CsvBatterStatLoader implements CommandLineRunner {
    private static final int SEASON = 2026;

    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final BatterStatRepository batterStatRepository;

    @Override
    public void run(String... args) throws Exception {
        if (batterStatRepository.existsBySeason(SEASON)) {
            return;
        }
        ClassPathResource resource = new ClassPathResource("data/batter-stats.csv");

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            reader.readLine();

            int count = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                if(line.isBlank()) {
                    continue;
                }
                String [] c = line.split(",", -1);
                if (c.length < 8) {
                    log.warn("항목 수가 맞지 않아 건너뜀 : {}", line);
                }
                String playerName= c[1].trim();
                String teamName = c[2].trim();

                Team team = teamRepository.findByName(teamName).orElse(null);
                if(team==null) {
                    log.warn("구단을 찾을 수 없어 건너뜀:{}", teamName);
                    continue;
                }
                Player player = playerRepository.findByNameAndTeamId(playerName, team.getId())
                        .orElseGet(()-> playerRepository.save(
                                new Player(playerName, "타자", null, null, team)));
                batterStatRepository.save(new BatterStat(
                        player,
                        Integer.valueOf(c[0].trim()),
                        toInt(c[3]),
                        toInt(c[4]),
                        toInt(c[5]),
                        toInt(c[6]),
                        toInt(c[7])));
                count++;
            }
            log.info("2026 타자 기록 {}건을 불러왔습니다.", count);
        }

    }
    private Integer toInt(String value) {
        if(value ==null || value.isBlank()) {
            return null;
        }
        return Integer.valueOf(value.trim());
    }
}

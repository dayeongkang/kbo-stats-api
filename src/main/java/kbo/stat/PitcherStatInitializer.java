
package kbo.stat;

import kbo.player.Player;
import kbo.player.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PitcherStatInitializer implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final PitcherStatRepository pitcherStatRepository;

    @Override
    public void run(String... args) {
        if (pitcherStatRepository.count() > 0) {
            return;
        }


        for (Player player : playerRepository.findAll()) {
                if(!"투수".equals(player.getPosition())) {
                    continue;
                }
                pitcherStatRepository.save(new PitcherStat(player, 2024, 30, 12, 7, 170.0, 150, 60));
                pitcherStatRepository.save(new PitcherStat(player, 2025, 28, 14, 6, 175.0, 160, 55));
        }
    }
}

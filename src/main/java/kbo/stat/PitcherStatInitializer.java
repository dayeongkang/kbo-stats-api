
package kbo.stat;

import kbo.player.Player;
import kbo.player.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
@RequiredArgsConstructor
public class PitcherStatInitializer implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final PitcherStatRepository pitcherStatRepository;

    @Override
    public void run(String... args) {
        if (pitcherStatRepository.count() > 0) {
            return;
        }

        int i = 0;
        for (Player player : playerRepository.findAll()) {
                if(!"투수".equals(player.getPosition())) {
                    continue;
                }
                pitcherStatRepository.save(new PitcherStat(player, 2024, 30, 8 + i, 10 - i, 160.0 + i * 5, 110 + i * 12, 70 - i * 4));
                pitcherStatRepository.save(new PitcherStat(player, 2025, 28, 9 + i, 9 - i, 165.0 + i * 5, 120 + i * 12, 68 - i * 4));
        }
    }
}

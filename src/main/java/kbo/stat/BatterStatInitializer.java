package kbo.stat;

import kbo.player.Player;
import kbo.player.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@RequiredArgsConstructor

public class BatterStatInitializer implements CommandLineRunner{

    private final PlayerRepository playerRepository;
    private final BatterStatRepository batterStatRepository;

    @Override
    public void run(String... args) {
        if(batterStatRepository.count() > 0){
            return;
        }
        int i=0;
        for (Player player : playerRepository.findAll()){
            if("투수".equals(player.getPosition())){
                continue;
            }
            int homeRuns = 8 + i * 4;
            batterStatRepository.save(new BatterStat(player, 2024, 138, 510, 150 + i * 3, homeRuns, 60 + i * 5));
            batterStatRepository.save(new BatterStat(player, 2025, 142, 530, 165 + i * 3, homeRuns + 3, 65 + i * 5));
        }
    }
}

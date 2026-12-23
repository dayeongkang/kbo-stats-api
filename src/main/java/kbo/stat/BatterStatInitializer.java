package kbo.stat;

import kbo.player.Player;
import kbo.player.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor

public class BatterStatInitializer implements CommandLineRunner{

    private final PlayerRepository playerRepository;
    private final BatterStatRepository batterStatRepository;

    @Override
    public void run(String... args) {
        if(batterStatRepository.count() > 0){
            return;
        }
        for (Player player : playerRepository.findAll()){
            if("투수".equals(player.getPosition())){
                continue;
            }
            batterStatRepository.save(new BatterStat(player, 2024, 138, 510, 150, 18, 80));
            batterStatRepository.save(new BatterStat(player, 2025, 142, 530, 165, 22, 91));
        }
    }
}

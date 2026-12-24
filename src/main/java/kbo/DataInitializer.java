package kbo;


import kbo.player.Player;
import kbo.player.PlayerRepository;
import kbo.team.Team;
import kbo.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
@Order(1)
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;

    @Override
    public void run(String... args) {
        if (teamRepository.count() > 0) {
            return;
        }
        Team lg = teamRepository.save(new Team("LG 트윈스", "서울", 1982));
        Team kia = teamRepository.save(new Team("KIA 타이거즈", "광주", 1982));
        Team samsung = teamRepository.save(new Team("삼성 라이온즈", "대구", 1982));
        Team doosan = teamRepository.save(new Team("두산 베어스", "서울", 1982));


        playerRepository.save(new Player("홍길동", "투수",LocalDate.of(1995, 3, 1), 11, lg));
        playerRepository.save(new Player("김철수", "타자",LocalDate.of(1998, 7, 15), 7, lg));
        playerRepository.save(new Player("박민수", "타자",LocalDate.of(1996, 2, 9), 24, lg));
        playerRepository.save(new Player("최동현", "투수",LocalDate.of(1997, 8, 21), 29, lg));

        playerRepository.save(new Player("이영희", "포수",LocalDate.of(1997, 5, 30), 22, kia));
        playerRepository.save(new Player("정우진", "투수",LocalDate.of(1994, 11, 3), 18, kia));
        playerRepository.save(new Player("강태양", "타자",LocalDate.of(1999, 1, 12), 8, kia));

        playerRepository.save(new Player("윤서준", "투수",LocalDate.of(1993, 6, 30), 21, samsung));
        playerRepository.save(new Player("조현우", "타자",LocalDate.of(1998, 4, 17), 5, samsung));
        playerRepository.save(new Player("한지호", "타자",LocalDate.of(1995, 9, 25), 33, samsung));

        playerRepository.save(new Player("임도윤", "투수",LocalDate.of(1996, 12, 8), 15, doosan));
        playerRepository.save(new Player("송민재", "타자",LocalDate.of(1997, 10, 2), 10, doosan));
        playerRepository.save(new Player("오세훈", "타자",LocalDate.of(1999, 5, 20), 2, doosan));


    }
}

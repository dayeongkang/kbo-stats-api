package kbo;



import kbo.team.Team;

import kbo.team.TeamRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;

import org.springframework.core.annotation.Order;

import org.springframework.stereotype.Component;



@Component

@Order(1)

@RequiredArgsConstructor

public class DataInitializer implements CommandLineRunner {



    private final TeamRepository teamRepository;



    @Override

    public void run(String... args) {

        if (teamRepository.count() > 0) {

            return;

        }



        teamRepository.save(new Team("LG 트윈스", "서울", null));

        teamRepository.save(new Team("두산 베어스", "서울", null));

        teamRepository.save(new Team("키움 히어로즈", "서울", null));

        teamRepository.save(new Team("SSG 랜더스", "인천", null));

        teamRepository.save(new Team("kt wiz", "수원", null));

        teamRepository.save(new Team("한화 이글스", "대전", null));

        teamRepository.save(new Team("삼성 라이온즈", "대구", null));

        teamRepository.save(new Team("롯데 자이언츠", "부산", null));

        teamRepository.save(new Team("NC 다이노스", "창원", null));

        teamRepository.save(new Team("KIA 타이거즈", "광주", null));

    }

}


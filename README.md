# Project Overview
- name : KBO Stats API
- purpose : 백엔드 개발 역량 향상 및 개인 포트폴리오 구축
- form : 개인 프로젝트

## Tech Stack
- java
- Spring Boot
- MySQL
- Spring Data JPA
- Git & GitHub

## Main Features
- 선수 목록 조회
- 선수 상세 정보 조회
- 선수 이름 검색
- 선수 정보 등록 및 수정
- 시즌별 선수 기록 조회

## Development Progress
- GitHub Repository 생성
- 데이터베이스 설계
- Spring Boot 프로젝트 생성
- 선수 조회 API 개발
- 선수 등록 및 수정 API 개발
- API 테스트
- 프로젝트 완성 


## 실행 방법



1. Docker Desktop 실행
2. 환경 파일 만들기: '.env.example'을 복사해
'.env'로 이름을 바꾸고, 'DB_PASSWORD'에 본인이 정한 DB 비밀번호를 입력합니다.
3. MySQL 실행
   docker compose up -d

4. 'KboStatsApiApplication' 실행
5. API 문서(Swagger) 확인: http://localhost:8080/swagger-ui/index.html

',env'는 '.gitignore'에 등록되어 있어 저장소에 올라가지 않습니다.



## API 목록



| 기능 | 메서드 | 주소 |

|---|---|---|

| 구단 전체 조회 | GET | /api/teams |

| 구단 상세 조회 | GET | /api/teams/{id} |

| 선수 전체 조회 | GET | /api/players |

| 구단별 선수 조회 | GET | /api/players?teamId={id} |

| 선수 상세 조회 | GET | /api/players/{id} |

| 타자 시즌 기록 조회 | GET | /api/players/{playerId}/batter-stats |

| 투수 시즌 기록 조회 | GET | /api/players/{playerId}/pitcher-stats |

| 홈런 순위 조회 | GET | /api/rankings/home-runs?season={year} |



## 테이블 구조



- team: 구단

- player: 선수 (team과 N:1)

- batter_stat: 타자 시즌 기록 (player와 N:1)

- pitcher_stat: 투수 시즌 기록 (player와 N:1)


## 보안



- DB 비밀번호는 코드에 넣지 않고 환경 파일로 분리했다


## 앞으로 할 일



- 실제 KBO 기록 데이터 입력

- 투수 기록 순위 API

- 예외 처리와 테스트 코드

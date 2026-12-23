package kbo.stat;

import jakarta.persistence.*;
import kbo.player.Player;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)

public class PitcherStat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id")
    private Player player;

    private Integer season;
    private Integer games;
    private Integer wins;
    private Integer losses;
    private Double inningsPitched;
    private Integer strikeouts;
    private Integer earnedRuns;

    public PitcherStat(Player player, Integer season, Integer games, Integer wins,
                            Integer losses, Double inningsPitched, Integer strikeouts, Integer earnedRuns) {
        this.player = player;
        this.season = season;
        this.games = games;
        this.wins = wins;
        this.losses = losses;
        this.inningsPitched = inningsPitched;
        this.strikeouts = strikeouts;
        this.earnedRuns = earnedRuns;
    }
}

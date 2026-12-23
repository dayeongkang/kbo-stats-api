package kbo.stat;

import jakarta.persistence.*;
import kbo.player.Player;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BatterStat {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id")
    private Player player;

    private Integer season;
    private Integer games;
    private Integer atBats;
    private Integer hits;
    private Integer homeRuns;
    private Integer rbi;

    public BatterStat(Player player, Integer season, Integer games,
                      Integer atBats, Integer hits, Integer homeRuns, Integer rbi) {
        this.player = player;
        this.season = season;
        this.games = games;
        this.atBats = atBats;
        this.hits = hits;
        this.homeRuns = homeRuns;
        this.rbi = rbi;
    }
}

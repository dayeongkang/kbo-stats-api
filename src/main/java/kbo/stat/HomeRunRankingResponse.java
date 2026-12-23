package kbo.stat;

import kbo.player.Player;

public record HomeRunRankingResponse(
    String playerName,
    String teamName,
    Integer season,
    Integer homeRuns
){
    public static HomeRunRankingResponse from(BatterStat stat) {
        Player player = stat.getPlayer();
        String teamName = player.getTeam() != null ? player.getTeam().getName() : null;

        return new HomeRunRankingResponse(
                player.getName(), teamName, stat.getSeason(), stat.getHomeRuns());

    }
}

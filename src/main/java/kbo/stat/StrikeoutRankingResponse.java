package kbo.stat;
import kbo.player.Player;

public record StrikeoutRankingResponse(
    String playerName,
    String teamName,
    Integer season,
    Integer strikeouts
) {
    public static StrikeoutRankingResponse from(PitcherStat stat) {
        Player player = stat.getPlayer();
        String teamName = player.getTeam() != null ? player.getTeam().getName() : null;

        return new StrikeoutRankingResponse(
                player.getName(), teamName, stat.getSeason(), stat.getStrikeouts());

    }
}


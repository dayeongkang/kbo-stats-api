package kbo.stat;

public record PitcherStatResponse(
        Long id,
        Integer season,
        Integer games,
        Integer wins,
        Integer losses,
        Double inningsPitched,
        Integer strikeouts,
        Integer earnedRuns,
        double era
) {
    public static PitcherStatResponse from(PitcherStat stat) {
        double era = 0.0;
        if (stat.getInningsPitched() != null && stat.getInningsPitched() > 0) {
            era = Math.round(stat.getEarnedRuns() * 9 / stat.getInningsPitched() * 100 / 100.0);

        }
        return new PitcherStatResponse(
                stat.getId(),
                stat.getSeason(),
                stat.getGames(),
                stat.getWins(),
                stat.getLosses(),
                stat.getInningsPitched(),
                stat.getStrikeouts(),
                stat.getEarnedRuns(),
                era

        );
    }
}

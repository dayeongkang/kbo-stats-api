package kbo.stat;

public record BatterStatResponse(
        Long id,
        Integer season,
        Integer games,
        Integer atBats,
        Integer hits,
        Integer homeRuns,
        Integer rbi,
        double battingAverage
) {
    public static BatterStatResponse from(BatterStat stat) {
        double average = 0.0;
        if (stat.getAtBats() != null && stat.getAtBats() > 0) {
            average = Math.round((double) stat.getHits() / stat.getAtBats() * 1000 / 1000.0);

        }
        return new BatterStatResponse(
                stat.getId(),
                stat.getSeason(),
                stat.getGames(),
                stat.getAtBats(),
                stat.getHits(),
                stat.getHomeRuns(),
                stat.getRbi(),
                average
        );
    }
}

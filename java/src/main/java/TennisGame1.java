import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class TennisGame1 implements TennisGame {
    public static final List<String> SCORE_LABEL = Arrays.asList("Love", "Fifteen", "Thirty", "Forty");

    private final Player firstPlayer;
    private final Player secondPlayer;

    public TennisGame1(String firstPlayerName, String secondPlayerName) {
        if(Objects.equals(firstPlayerName, secondPlayerName)) {
            throw new IllegalArgumentException("Player names cannot be the same.");
        }
        this.firstPlayer = new Player(firstPlayerName);
        this.secondPlayer = new Player(secondPlayerName);
    }

    public void wonPoint(String playerName) {
        if (firstPlayer.hasName(playerName)) {
            firstPlayer.wonPoint();
        }
        else if (secondPlayer.hasName(playerName)) {
            secondPlayer.wonPoint();
        } else {
            throw new IllegalArgumentException("Invalid player name.");
        }
    }

    public String getScore() {
        if (firstPlayer.hasSameScoreAs(secondPlayer)) {
            return formatTiedScore(firstPlayer.getScore());
        }
        if (isOnePlayerInAdvantage(firstPlayer, secondPlayer)) {
            return formatAdvantageScore(firstPlayer, secondPlayer);
        }
        return formatRegularScore(firstPlayer, secondPlayer);
    }

    private String formatTiedScore(Integer score) {
        return switch (score) {
            case 0, 1, 2 -> String.format("%s-All", SCORE_LABEL.get(score));
            default -> "Deuce";
        };
    }

    private String formatAdvantageScore(Player firstPlayer, Player secondPlayer) {
        if(firstPlayer.hasAdvantageOver(secondPlayer)) {
            return formatPlayerAdvantage(firstPlayer, secondPlayer);
        }
        return formatPlayerAdvantage(secondPlayer, firstPlayer);
    }

    private String formatPlayerAdvantage(Player player, Player otherPlayer) {
        if (player.hasWinOver(otherPlayer)) {
            return String.format("Win for %s", player.getName());
        }
        return String.format("Advantage %s", player.getName());
    }

    private String formatRegularScore(Player firstPlayer, Player secondPlayer) {
        String firstPlayerScoreLabel = SCORE_LABEL.get(firstPlayer.getScore());
        String secondPlayerScoreLabel = SCORE_LABEL.get(secondPlayer.getScore());
        return String.format("%s-%s", firstPlayerScoreLabel, secondPlayerScoreLabel);
    }

    private boolean isOnePlayerInAdvantage(Player firstPlayer, Player secondPlayer) {
        return firstPlayer.hasAdvantageOver(secondPlayer) || secondPlayer.hasAdvantageOver(firstPlayer);
    }

    private static class Player {
        private final String name;
        private Integer score;

        public Player(String name) {
            this.name = name;
            this.score = 0;
        }

        public String getName() {
            return name;
        }

        public Integer getScore() {
            return score;
        }

        public void wonPoint() {
            this.score += 1;
        }

        public Boolean hasSameScoreAs(Player otherPlayer) {
            return this.score.equals(otherPlayer.getScore());
        }

        public Boolean hasAdvantageOver(Player otherPlayer) {
            return this.score >= 4 && (this.score - otherPlayer.getScore()) >= 1;
        }

        public Boolean hasWinOver(Player otherPlayer) {
            return this.score >= 4 && (this.score - otherPlayer.getScore()) >= 2;
        }

        public Boolean hasName(String playerName) {
            return this.name.equals(playerName);
        }
    }
}

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class TennisGame1 implements TennisGame {
    public static final List<String> SCORE_LIST = Arrays.asList("Love", "Fifteen", "Thirty", "Forty");

    private final Player firstPlayer;
    private final Player secondPlayer;

    public TennisGame1(String firstPlayerName, String secondPlayerName) {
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
            return processEqualScores(firstPlayer.getScore());
        }
        if (isPlayerInAdvantage(firstPlayer, secondPlayer)) {
            return processScoreAdvantage(firstPlayer, secondPlayer);
        }
        return processGameScore(firstPlayer, secondPlayer);
    }

    private boolean isPlayerInAdvantage(Player firstPlayer, Player secondPlayer) {
        return firstPlayer.hasAdvantageOver(secondPlayer) || secondPlayer.hasAdvantageOver(firstPlayer);
    }

    private String processGameScore(Player firstPlayer, Player secondPlayer) {
        String firstPlayerScore = SCORE_LIST.get(firstPlayer.getScore());
        String secondPlayerScore = SCORE_LIST.get(secondPlayer.getScore());
        return firstPlayerScore + "-" + secondPlayerScore;
    }

    private String processScoreAdvantage(Player firstPlayer, Player secondPlayer) {
        if(firstPlayer.hasAdvantageOver(secondPlayer)) {
            return processPlayerAdvantage(firstPlayer, secondPlayer);
        }
        return processPlayerAdvantage(secondPlayer, firstPlayer);
    }

    private String processPlayerAdvantage(Player player, Player otherPlayer) {
        if (player.hasWinOver(otherPlayer)) {
            return String.format("Win for %s", player.getName());
        }
        return String.format("Advantage %s", player.getName());
    }

    private String processEqualScores(Integer score) {
        return switch (score) {
            case 0, 1, 2 -> String.format("%s-All", SCORE_LIST.get(score));
            default -> "Deuce";
        };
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

        public boolean hasAdvantageOver(Player otherPlayer) {
            return this.score >= 4 && (this.score - otherPlayer.getScore()) >= 1;
        }

        public boolean hasWinOver(Player otherPlayer) {
            return this.score >= 4 && (this.score - otherPlayer.getScore()) >= 2;
        }

        public boolean hasName(String playerName) {
            return this.name.equals(playerName);
        }
    }
}

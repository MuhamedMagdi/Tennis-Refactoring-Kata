import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class TennisGame1 implements TennisGame {

    public static final String ADVANTAGE= "Advantage";
    public static final String WIN_FOR = "Win for";
    public static final List<String> SCORE_LIST = Arrays.asList("Love", "Fifteen", "Thirty", "Forty");
    public static final String DEUCE = "Deuce";
    public static final String ALL = "All";

    private int m_score1 = 0;
    private int m_score2 = 0;
    private String firstPlayerName;
    private String secondPlayerName;
    private final Player firstPlayer;
    private final Player secondPlayer;

    public TennisGame1(String firstPlayerName, String secondPlayerName) {
        this.firstPlayerName = firstPlayerName;
        this.secondPlayerName = secondPlayerName;
        this.firstPlayer = new Player(firstPlayerName);
        this.secondPlayer = new Player(secondPlayerName);
    }

    public void wonPoint(String playerName) {
        if (Objects.equals(playerName, firstPlayerName)) {
            m_score1 += 1;
            firstPlayer.wonPoint();
        }
        else {
            m_score2 += 1;
            secondPlayer.wonPoint();
        }
    }

    public String getScore() {
        if (firstPlayer.hasSameScoreAs(secondPlayer))
        {
            return processEqualScores(firstPlayer.getScore());
        }
        if (isPlayerInAdvantage(firstPlayer, secondPlayer))
        {
            return processScoreAdvantage(firstPlayer, secondPlayer);
        }
        return processGameScore(firstPlayer.getScore(), secondPlayer.getScore());
    }

    private boolean isPlayerInAdvantage(Player firstPlayer, Player secondPlayer) {
        return firstPlayer.hasAdvantageOver(secondPlayer) || secondPlayer.hasAdvantageOver(firstPlayer);
    }

    private String processGameScore(Integer firstScore, Integer secondScore) {
        String firstPlayerScore = SCORE_LIST.get(firstScore);
        String secondPlayerScore = SCORE_LIST.get(secondScore);
        return firstPlayerScore + "-" + secondPlayerScore;
    }

    private String processScoreAdvantage(Player firstPlayer, Player secondPlayer) {
        if(firstPlayer.hasAdvantageOver(secondPlayer)) {
            return processPlayerAdvantage(firstPlayer, secondPlayer);
        }
        return processPlayerAdvantage(secondPlayer, firstPlayer);
    }

    private String processPlayerAdvantage(Player player, Player otherPlayer) {
        if (player.hasWinOver(otherPlayer)) return String.format("%s %s", WIN_FOR, player.getName());
        return String.format("%s %s", ADVANTAGE, player.getName());
    }

    private String processEqualScores(Integer score) {
        return switch (score) {
            case 0, 1, 2 -> String.format("%s-%s", SCORE_LIST.get(score), ALL);
            default -> DEUCE;
        };
    }

    private class Player {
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
    }
}

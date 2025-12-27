import java.util.Arrays;
import java.util.List;

public class TennisGame1 implements TennisGame {

    public static final String ADVANTAGE_PLAYER_1 = "Advantage player1";
    public static final String ADVANTAGE_PLAYER_2 = "Advantage player2";
    public static final String WIN_FOR_PLAYER_1 = "Win for player1";
    public static final String WIN_FOR_PLAYER_2 = "Win for player2";
    public static final List<String> SCORE_LIST = Arrays.asList("Love", "Fifteen", "Thirty", "Forty");
    public static final String DEUCE = "Deuce";
    public static final String ALL = "All";

    private int m_score1 = 0;
    private int m_score2 = 0;
    private String firstPlayerName;
    private String secondPlayerName;

    public TennisGame1(String firstPlayerName, String secondPlayerName) {
        this.firstPlayerName = firstPlayerName;
        this.secondPlayerName = secondPlayerName;
    }

    public void wonPoint(String playerName) {
        if (playerName == "player1")
            m_score1 += 1;
        else
            m_score2 += 1;
    }

    public String getScore() {
        String score = "";
        if (isEqualScore(m_score1, m_score2))
        {
            return processEqualScores(m_score1);
        }
        if (isGamePoint(m_score1, m_score2))
        {
            return processScoreAdvantage(m_score1, m_score2);
        }
        return processGameScore(score);
    }

    private boolean isGamePoint(Integer firstScore, Integer secondScore) {
        return firstScore >= 4 || secondScore >= 4;
    }

    private boolean isEqualScore(Integer firstScore, Integer secondScore) {
        return firstScore.equals(secondScore);
    }

    private String processGameScore(String score) {
        int tempScore;
        for (int i = 1; i<3; i++)
        {
            if (i==1) tempScore = m_score1;
            else { score +="-"; tempScore = m_score2;}
            switch(tempScore)
            {
                case 0:
                    score +="Love";
                    break;
                case 1:
                    score +="Fifteen";
                    break;
                case 2:
                    score +="Thirty";
                    break;
                case 3:
                    score +="Forty";
                    break;
            }
        }
        return score;
    }

    private String processScoreAdvantage(Integer firstScore, Integer secondScore) {
        if(firstScore > secondScore) {
            return processPlayerOneAdvantage(firstScore, secondScore);
        }
        return processPlayerTwoAdvantage(firstScore, secondScore);
    }

    private String processPlayerTwoAdvantage(Integer firstScore, Integer secondScore) {
        if (secondScore - firstScore == 1) return ADVANTAGE_PLAYER_2;
        return WIN_FOR_PLAYER_2;

    }

    private String processPlayerOneAdvantage(Integer firstScore, Integer secondScore) {
        if (firstScore - secondScore == 1) return ADVANTAGE_PLAYER_1;
        return WIN_FOR_PLAYER_1;
    }

    private String processEqualScores(Integer score) {
        return switch (score) {
            case 0, 1, 2 -> String.format("%s-%s", SCORE_LIST.get(score), ALL);
            default -> DEUCE;
        };
    }
}

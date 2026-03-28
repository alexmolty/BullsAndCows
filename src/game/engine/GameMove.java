package game.engine;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class GameMove {
    private String userInput;
    private final int bulls;
    private final int cows;
    private final int attempt;
    private final LocalTime timestamp;

    public GameMove(String userInput, int bulls, int cows, int attempt) {
        this.userInput = userInput;
        this.bulls = bulls;
        this.cows = cows;
        this.attempt = attempt;
        this.timestamp = LocalTime.now();
    }

    public String getUserInput() {
        return userInput;
    }

    public int getBulls() {
        return bulls;
    }

    public int getCows() {
        return cows;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        return String.format("%d. %s (%s bulls, %s cows) [%s] ", attempt, userInput, bulls, cows, timestamp.format(dtf));
    }
}

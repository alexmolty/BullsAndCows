package game.engine;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class GameEngine {
    private final String secretCode;
    private final List<GameMove> history;

    public List<GameMove> getHistory() {
        return history;
    }

    public GameEngine() {
        this.secretCode = stringNumber();
        this.history = new LinkedList<>();
    }

    public GameEngine(String fixedCode) {
        // для тестов
        this.secretCode = fixedCode;
        this.history = new LinkedList<>();
    }

    public String getSecretCode() {
        return secretCode;
    }

    private static LinkedHashSet<Integer> generateNumber() {
        Random rand = new Random();
        LinkedHashSet<Integer> setDigits = new LinkedHashSet<>();
        while (setDigits.size() != 4) {
            setDigits.add(rand.nextInt(1, 10));
        }
        return setDigits;
    }

    private static String stringNumber() {
        StringBuilder sb = new StringBuilder();
        LinkedHashSet<Integer> setDigits = generateNumber();
        for (int digit : setDigits) {
            sb.append(digit);
        }
        return sb.toString();
    }

    public GameMove newMove(String userInput, int attempt) {
        int bulls = 0;
        int cows = 0;
        String validInput = userInput.trim().toLowerCase();
        if (validInput.length() > 4) {
            validInput = userInput.substring(0, 4); // убираем лишние символы
        }

        for (int i = 0; i < validInput.length(); i++) {
            char userChar = validInput.charAt(i);
            char secretChar = secretCode.charAt(i);
            if (userChar == secretChar) {
                bulls++;
            } else if (secretCode.indexOf(userChar) != -1) {
                cows++;
            }
        }
        GameMove move = new GameMove(userInput, bulls, cows, attempt);
        history.add(move);
        return move;
    }
}

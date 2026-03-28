package game;


import game.engine.GameEngine;
import game.engine.GameMove;
import game.engine.HistoryLogger;

import java.io.IOException;
import java.util.Scanner;

public class GameApplication {
    public static void main(String[] args) throws IOException {
        GameEngine engine = new GameEngine();
        Scanner sc = new Scanner(System.in);
        System.out.println("Guess the 4-digit number.");
        System.out.println("('exit' -  finish game. 'hist' - all moves.)");
        int attempt = 0;
        while (true) {
            System.out.print(">");
            String guess = sc.nextLine();
            if (guess.isBlank()) {
                continue;
            }
            if (guess.equalsIgnoreCase("exit")) {
                System.out.println("Number was: " + engine.getSecretCode());
                break;
            }
            if (guess.equalsIgnoreCase("hist")) {
                for (GameMove m : engine.getHistory()) {
                    System.out.println(m);
                }
                continue;
            }
            attempt++;
            GameMove move = engine.newMove(guess, attempt);
            System.out.println(attempt + ". Guess: " + guess + " Bulls:" + move.getBulls() + " Cows: " + move.getCows());
            if (move.getBulls() == 4) {
                System.out.println("You win!");
                boolean isSaved = false;
                while (!isSaved) {
                    System.out.println("Print path to save your history (example: C:/Games) or 'exit'");
                    String pathName = sc.nextLine();
                    if (pathName.equalsIgnoreCase("exit")) {
                        break;
                    }
                    isSaved = HistoryLogger.generateFileLogger(engine.getHistory(), pathName);
                }
                break;
            }
        }
        sc.close();
    }
}

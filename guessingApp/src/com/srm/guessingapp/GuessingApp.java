package com.srm.guessingapp;

import java.util.Scanner;

public class GuessingApp {

    public static void main(String[] args) throws InvalidInputException {

        Scanner sc = new Scanner(System.in);
        boolean restart;

        do {
            System.out.println("===================================");
            System.out.println("Welcome to the Guessing App");
            System.out.println("===================================");

            System.out.print("Enter player name: ");
            String playerName = sc.nextLine();

            GameConfig gameConfig = new GameConfig();
            gameConfig.showResult();

            int attempts = 0;
            int hintsUsed = 0;
            boolean win = false;

            while (attempts < gameConfig.getMAX_ATTEMPTS()) {

                System.out.println("Enter your guess:");
                int guess = ValidationService.validatedateInput((sc.nextLine()));
                attempts++;

                String result = GuessValidator.validateGuess(
                        guess,
                        gameConfig.getTargetNumber()
                );

                if (!"Correct".equals(result)
                        && hintsUsed < gameConfig.getMaxHints()) {

                    hintsUsed++;
                    System.out.println(
                            HintService.generateHint(
                                    gameConfig.getTargetNumber(),
                                    hintsUsed
                            )
                    );
                }

                System.out.println(result);

                if ("Correct".equals(result)) {
                    win = true;
                    break;
                }
            }

            StorageService.saveResult(playerName, attempts, win);
            restart = GameController.restartGame(sc);

        } while (restart);

        sc.close();
    }
}

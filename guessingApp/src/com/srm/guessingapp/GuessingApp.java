package com.srm.guessingapp;

import java.util.Scanner;

public class GuessingApp {

    public static void main(String[] args) throws InvalidInputException {

        System.out.println("Welcome to the Guessing App");

        GameConfig gameConfig = new GameConfig();
        gameConfig.showResult();

        Scanner sc = new Scanner(System.in);

        int attempts = 0;
        int hintsUsed = 0;

        while (attempts < gameConfig.getMAX_ATTEMPTS()) {

            System.out.println("Enter your guess:");
            int guess = ValidationService.validatedateInput(sc.nextLine());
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
                break;
            }
        }

        sc.close();
    }
}

package com.srm.guessingapp;

import java.util.Scanner;

public class GuessingApp {
    public static void main(String[] args) {
        System.out.println("Welcome to the Guessing App");
        GameConfig gameConfig = new GameConfig();
        gameConfig.showResult();

        Scanner sc=new Scanner(System.in);
        int attempts = 0;

        while (attempts< gameConfig.getMAX_ATTEMPTS()){
            System.out.println("Enter your guess:");
            int guess = sc.nextInt();
            attempts++;

            String result=GuessValidator.validateGuess(guess,gameConfig.getTargetNumber());
            System.out.println(result);
            if("Correct".equals(result)){
                break;
            }
        }
    }
}

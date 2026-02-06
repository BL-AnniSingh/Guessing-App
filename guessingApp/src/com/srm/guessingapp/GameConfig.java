package com.srm.guessingapp;

import java.util.Random;

public class GameConfig {
    private final int MIN=1;
    private final int MAX=100;
    private final int MAX_ATTEMPTS=7;
    private final int MAX_Hints=3;

    int targetNumber;

    public GameConfig() {
        Random rand = new Random();
        this.targetNumber = rand.nextInt(MAX-MIN+1)+MIN;
    }
    public int getTargetNumber() {
        return targetNumber;
    }

    public int getMAX_ATTEMPTS() {
        return MAX_ATTEMPTS;
    }

    public int getMaxHints() {
        return MAX_Hints;
    }

    public void showResult(){
        System.out.println("Guess a number between "+ MIN+" and "+ MAX+" :");
        System.out.println("You have " + MAX_ATTEMPTS+" attempts");
        System.out.println("Hints will be provided after wrong guesses.\n");
    }

}

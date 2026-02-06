package com.srm.guessingapp;

public class GuessValidator {
    public static  String validateGuess(int guess,int target){
        if (guess == target){
            return "Guess Correct!";
        }

        else if (guess < target){
            return "Guess low";
        }
        return "High";

    }
}

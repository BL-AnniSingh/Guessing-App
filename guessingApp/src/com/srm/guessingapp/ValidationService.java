package com.srm.guessingapp;

public class ValidationService {
    public static int validatedateInput(String input) throws InvalidInputException{
        try {
            int value = Integer.parseInt(input);
            if (value < 1 || value > 100) {
                throw new InvalidInputException("Date must be between 1 and 100");
            }
            return value;
        }
        catch (NumberFormatException e) {
            throw new InvalidInputException("Date must be between 1 and 100");
        }
    }
}

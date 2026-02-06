package com.srm.guessingapp;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class StorageService {
    public static void saveResult(String player,int attempts,boolean win){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("results.txt",true))) {
            bw.write("Player: "+player +"  ,Attempts: "+ attempts + " ,Result: "+ (win ?"WIN" : "LOSE"));
            bw.newLine();

        }
        catch (IOException e)
        {
            System.out.println("Unable to save game result");
        }
    }
}

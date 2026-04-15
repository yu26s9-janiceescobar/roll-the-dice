package com.pluralsight;
//Returns random number between 1 and 6 to simulate dice rolls
public class Dice {
    public int roll(){
        int randomNum = (int)(Math.random() * 6) + 1;
        return randomNum;
    }

}

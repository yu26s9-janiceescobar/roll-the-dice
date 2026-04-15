package com.pluralsight;
/*Stores counters for sum 2, 4, 6, 7 and keeps track of how many times
* they repeat */
public class RepeatingNumbers {
    private int counterTwo;
    private int counterFour;
    private int counterSix;
    private int counterSeven;

    public int getCounterTwo(){
        return counterTwo;
    }
    public void incrementCounterTwo(){
        counterTwo++;
    }

    public int getCounterFour(){
        return counterFour;
    }
    public void incrementCounterFour(){
        counterFour++;
    }

    public int getCounterSix(){
        return counterSix;
    }
    public void incrementCounterSix(){
        counterSix++;
    }

    public int getCounterSeven(){
        return counterSeven;
    }
    public void incrementCounterSeven(){
        counterSeven++;
    }
}


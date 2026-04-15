package com.pluralsight;
/* Displays the outcome of rolling two dice and their sum 100 times
*and counts and displays how many times the sums 2, 4, 6, and 7 appear. */
public class RollDice {
    static RepeatingNumbers repeatNum = new RepeatingNumbers();
    //Increments the matching counter if the sum is 2, 4, 6, or 7.
    public static void counter(int num) {
        switch (num) {
            case 2:
                repeatNum.incrementCounterTwo();
                break;
            case 4:
                repeatNum.incrementCounterFour();
                break;
            case 6:
                repeatNum.incrementCounterSix();
                break;
            case 7:
                repeatNum.incrementCounterSeven();
                break;
            default:
                break;
        }
    }
    public static void display(){
        System.out.println("The sum of 2 appeared " + repeatNum.getCounterTwo() + " times.");
        System.out.println("The sum of 4 appeared " + repeatNum.getCounterFour() + " times.");
        System.out.println("The sum of 6 appeared " + repeatNum.getCounterSix() + " times.");
        System.out.println("The sum of 7 appeared " + repeatNum.getCounterSeven() + " times.");
    }
    //Rolls dice 100 times and displays each roll and sum and tracks repeat sums of 2, 4, 6, 7.
    public static void main(String[] args){
        int roll1;
        int roll2;

        int i = 0;
        Dice dice = new Dice();
        while (i < 100) {
            roll1 = dice.roll();
            roll2 = dice.roll();
            int sum = roll1 + roll2;
            counter(sum);
            System.out.printf("Roll %d: %d - %d Sum: %d%n", i, roll1, roll2, sum);
            i++;
        }
        display();

    }
}


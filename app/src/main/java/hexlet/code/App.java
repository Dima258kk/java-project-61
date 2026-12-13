package hexlet.code;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println(
                "Please enter the game number and press Enter.\n"
                        + "1 - Greet\n"
                        + "2 - Even\n"
                        + "3 - Calc\n"
                        + "4 - GCD\n"
                        + "5 - Progression\n"
                        + "6 - Prime\n"
                        + "0 - Exit");
        Scanner scannerChoice = new Scanner(System.in);
        int number = scannerChoice.nextInt();
        if (number == 2) {
            System.out.println("Your choice: 2");
            System.out.println("Welcome to the Brain Games!");
            Game_even.even();
        }
        if (number == 3) {
            System.out.println("Your choice: 3");
            System.out.println("Welcome to the Brain Games!");
            Calculator.calc();
        }
        if (number == 4) {
            System.out.println("Your choice: 4");
            System.out.println("Welcome to the Brain Games!");
            Greatest_divisor.gcd();
        }
        if (number == 5) {
            System.out.println("Your choice: 5");
            System.out.println("Welcome to the Brain Games!");
            Progression.progres();
        }
        if (number == 6) {
            System.out.println("Your choice: 6");
            System.out.println("Welcome to the Brain Games!");
            Prime.pri();
        }
    }
}

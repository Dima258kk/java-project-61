package hexlet.code;

import hexlet.code.games.*;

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
        System.out.print("Your choice: ");
        String number = scannerChoice.nextLine();

        if (number.equals("1")) {
            System.out.println("Welcome to the Brain Games!");
            Cli.cli();
        }

        if (number.equals("2")) {
            System.out.println("Welcome to the Brain Games!");
            GameEven.play();
        }
        if (number.equals("3")) {
            System.out.println("Welcome to the Brain Games!");
            Calculator.calc();
        }
        if (number.equals("4")) {
            System.out.println("Welcome to the Brain Games!");
            Greatest_divisor.gcd();
        }
        if (number.equals("5")) {
            System.out.println("Welcome to the Brain Games!");
            Progression.progres();
        }
        if (number.equals("6")) {
            System.out.println("Welcome to the Brain Games!");
            Prime.pri();
        }
    }
}

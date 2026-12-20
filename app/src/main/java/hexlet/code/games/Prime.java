package hexlet.code.games;

import java.util.Random;
import java.util.Scanner;

public class Prime {

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        var divider = 2;

        while (divider <= number / 2) {
            if (number % divider == 0) {
                return false;
            }

            divider += 1;
        }

        return true;
    }

    public static void pri() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.print("May I have your name? ");
        String userName = scanner.nextLine();
        System.out.println("Hello, " + userName + "!");
        System.out.println("Answer 'yes' if given number is prime. Otherwise answer 'no'. ");
        for (int i = 0; i < 3; i++) {
            int number = random.nextInt(21);
            System.out.println("Question: " + number);
            String answer = scanner.nextLine();

            boolean correct = isPrime(number) == answer.equals("yes");
            System.out.println("Your answer: " + answer);
            if (correct) {
                System.out.println("Correct!");
            } else {
                String correctAnswer = isPrime(number) ? "yes" : "no";

                System.out.println(
                        "'"
                                + answer
                                + "' is wrong answer ;(. Correct answer was '"
                                + correctAnswer
                                + "'.");
                System.out.println("Let's try again, " + userName + "!");
                scanner.close();
                return;
            }
        }
        System.out.println("Congratulations, " + userName + "!");
        scanner.close();
    }
}

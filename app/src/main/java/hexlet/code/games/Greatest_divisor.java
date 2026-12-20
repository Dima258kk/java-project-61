package hexlet.code.games;

import java.util.Random;
import java.util.Scanner;

public class Greatest_divisor {
    private static final Random random = new Random();

    public static int gcdnumber(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void gcd() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("May I have your name? ");
        String userName = scanner.nextLine();
        System.out.println("Hello, " + userName + "!");
        System.out.println(" Find the greatest common divisor of given numbers. ");
        for (int i = 0; i < 3; i++) {
            int firstnumber = random.nextInt(20);
            int secondnumber = random.nextInt(20);

            System.out.println("Question: " + firstnumber + " " + secondnumber);
            String answer = scanner.nextLine().trim();
            System.out.println("Your answer: " + answer);

            int correct = gcdnumber(firstnumber, secondnumber);

            if (answer.equals(String.valueOf(correct))) {
                System.out.println("Correct!");
            } else {
                System.out.println(
                        answer
                                + " is wrong answer ;(. Correct answer was "
                                + correct
                                + ". "
                                + "Let's try again, "
                                + userName
                                + "!");
                scanner.close();
                return;
            }
        }
        System.out.println("Congratulations, " + userName + "!");
        scanner.close();
    }
}

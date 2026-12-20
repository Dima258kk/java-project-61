package hexlet.code.games;

import java.util.Random;
import java.util.Scanner;

public class Progression {
    private static final Random random = new Random();

    public static String[] methodProgression() {
        int numbers = random.nextInt(101);
        int[] items = new int[10];
        items[0] = numbers;
        int index = numbers;

        for (int i = 1; i < 10; i++) {
            items[i] = index + 2;
            index = items[i];
        }
        String[] newstring = new String[items.length];
        for (int i = 0; i < 10; i++) {
            String s = Integer.toString(items[i]);
            newstring[i] = s;
        }

        return newstring;
    }

    public static void progres() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("May I have your name? ");
        String userName = scanner.nextLine();
        System.out.println("Hello, " + userName + "!");
        System.out.println("What number is missing in the progression? ");

        for (int i = 0; i < 3; i++) {
            String[] item = methodProgression();
            int choiceNumberCase = random.nextInt(item.length);
            String numb = item[choiceNumberCase];
            item[choiceNumberCase] = "..";
            String result = "";

            for (int y = 0; y < 10; y++) {
                result = result + item[y] + " ";
            }

            System.out.println("Question: " + result);
            int answer = scanner.nextInt();
            System.out.println("Your answer: " + answer);
            if (Integer.toString(answer).equals(numb)) {
                System.out.println("Correct!");
            } else {
                System.out.println(
                        answer
                                + " is wrong answer ;(. Correct answer was "
                                + numb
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

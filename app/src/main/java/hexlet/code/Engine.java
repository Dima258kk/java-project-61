package hexlet.code;

import java.util.Scanner;

    public final class Engine {
        public static final int ROUNDS_COUNT = 3;
        private static final int QUESTION_INDEX = 0;
        private static final int ANSWER_INDEX = 1;

        public static void run(String description, String[][] rounds) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("May I have your name? ");
            String userName = scanner.nextLine();
            System.out.println("Hello, " + userName + "!");
            System.out.println(description);

            for (String[] round : rounds) {
                System.out.println("Question: " + round[QUESTION_INDEX]);
                System.out.print("Your answer: ");
                String answer = scanner.nextLine();

                if (!answer.equals(round[ANSWER_INDEX])) {
                    System.out.println("'" + answer + "' is wrong answer ;(. Correct answer was '"
                            + round[ANSWER_INDEX] + "'.");
                    System.out.println("Let's try again, " + userName + "!");
                    return;
                }
                System.out.println("Correct!");
            }

            System.out.println("Congratulations, " + userName + "!");
        }

        private Engine() { }
    }


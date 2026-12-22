package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Calculator {
    private static final Random random = new Random();

    public static char predicateoperat() {
        char[] operators = {'+', '-', '*'};
        int number = random.nextInt(3);
        return operators[number];
    }

    public static void play() {
        String description = "What is the result of the expression? ";
        String[][] rounds = new String[Engine.ROUNDS_COUNT][2];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int firstnumber = random.nextInt(20);
            int secondnumber = random.nextInt(20);
            char operation = predicateoperat();
            int correctAnswer =
                    switch (operation) {
                        case '+' -> firstnumber + secondnumber;
                        case '-' -> firstnumber - secondnumber;
                        case '*' -> firstnumber * secondnumber;
                        default -> 0;
                    };
            rounds[i][0] = firstnumber + " " + operation + " " + secondnumber;
            rounds[i][1] = Integer.toString(correctAnswer);
        }
        Engine.run(description, rounds);
    }
}

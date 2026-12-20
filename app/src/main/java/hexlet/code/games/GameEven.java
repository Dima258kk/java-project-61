package hexlet.code.games;

import hexlet.code.Engine;

import java.util.Random;

public final class GameEven {
    public static final int YES = 1;
    public static final int NO = 2;
    private static final int MAX_NUMBER = 100;

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void play() {
        String description = "Answer 'yes' if the number is even, otherwise answer 'no'.";
        String[][] rounds = new String[Engine.ROUNDS_COUNT][2];

        Random random = new Random();
        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int number = random.nextInt(MAX_NUMBER + 1);
            rounds[i][0] = Integer.toString(number);
            rounds[i][1] = isEven(number) ? "yes" : "no";
        }

        Engine.run(description, rounds);
    }
}

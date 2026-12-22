package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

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

    public static void play() {
        String description = " Find the greatest common divisor of given numbers. ";
        String[][] rounds = new String[Engine.ROUNDS_COUNT][2];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int firstnumber = random.nextInt(20);
            int secondnumber = random.nextInt(20);
            int correct = gcdnumber(firstnumber, secondnumber);
            rounds[i][0] = firstnumber + " " + secondnumber;
            rounds[i][1] = Integer.toString(correct);
        }
        Engine.run(description, rounds);
    }
}

package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Prime {
    private static final Random random = new Random();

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

    public static void play() {
        String description = "Answer 'yes' if given number is prime. Otherwise answer 'no'. ";
        String[][] rounds = new String[Engine.ROUNDS_COUNT][2];
        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int number = random.nextInt(21);
            rounds[i][0] = Integer.toString(number);
            rounds[i][1] = isPrime(number) ? "yes" : "no";
        }

        Engine.run(description, rounds);
    }
}

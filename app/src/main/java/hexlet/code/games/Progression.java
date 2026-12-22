package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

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

    public static void play() {
        String description = "What number is missing in the progression? ";
        String[][] rounds = new String[Engine.ROUNDS_COUNT][2];
        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            String[] item = methodProgression();
            int choiceNumberCase = random.nextInt(item.length);
            String numb = item[choiceNumberCase];
            item[choiceNumberCase] = "..";
            String result = "";
            for (int y = 0; y < 10; y++) {
                result = result + item[y] + " ";
            }
            rounds[i][0] = result;
            rounds[i][1] = numb;
        }
        Engine.run(description, rounds);
    }
}

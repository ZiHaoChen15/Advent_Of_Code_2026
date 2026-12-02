package AoC_2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AoC_2026_day2part1 {
    public static void main(String[] args) throws IOException {
        String strOne = Files.readString(Path.of("large_input_day2_2026.txt")).trim();
        char[] letters = strOne.toCharArray();

        int[] numbers = new int[letters.length];
        
        for (int i = 0; i < letters.length; i++) {
            numbers[i] = switch (Character.toLowerCase(letters[i])) {
                case 'r' -> 1;
                case 'o' -> 2;
                case 'y' -> 3;
                case 'g' -> 4;
                case 'b' -> 5;
                case 'v' -> 6;
                default -> 0;
            };
        }

        int position = 1;
        int distance = 0;

        for (int num : numbers) {
            if (position == num) {
                distance += 6;
            } else if (position < num) {
                distance += (num - position);
                position = num;
            } else if (position > num) {
                distance += ((6 - position) + num);
                position = num;
            }
        }
        System.out.print(distance);
    }
}
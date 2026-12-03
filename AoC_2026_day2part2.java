package AoC_2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AoC_2026_day2part2 {
    public static void main(String[] args) throws IOException {
        String strOne = Files.readString(Path.of("large_input_day2_2026.txt")).trim();
        char[] letters = strOne.toCharArray();

        int[] counts = new int[7];
        int remaining = 0;

        for (char c : letters) {
            int num = switch (Character.toLowerCase(c)) {
                case 'r' -> 1;
                case 'o' -> 2;
                case 'y' -> 3;
                case 'g' -> 4;
                case 'b' -> 5;
                case 'v' -> 6;
                default -> 0;
            };
            
            if (num != 0) {
                counts[num]++;
                remaining++;
            }
        }

        int current = 1;
        long totalDistance = 0;

        while (remaining > 0) {
            for (int dist = 6; dist >= 1; dist--) {
                int target = ((current - 1 + dist) % 6) + 1;
                if (counts[target] > 0) {
                    counts[target]--;
                    remaining--;
                    totalDistance += dist;
                    current = target;
                    break;
                }
            }
        }
        System.out.println("Total distance traveled: " + totalDistance);
    }
}
package AoC_2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class AoC_2026_day3part2 {

    record Point(int r, int c) {}

    // You can make this more efficient by using Hashset for searches.
    
    public static int countAllSquares(List<String> grid) {
        List<Point> trees = new ArrayList<>();
        for (int r = 0; r < grid.size(); r++) {
            String row = grid.get(r);
            for (int c = 0; c < row.length(); c++) {
                if (row.charAt(c) == '#') {
                    trees.add(new Point(r, c));
                }
            }
        }
        int matches = 0;

        for (int i = 0; i < trees.size(); i++) {
            Point a = trees.get(i);
            for (int j = i + 1; j < trees.size(); j++) {
                Point b = trees.get(j);
                int dr = b.r() - a.r();
                int dc = b.c() - a.c();
                if (((dr ^ dc) & 1) != 0) {
                    continue;
                }
                int sumR = a.r() + b.r();
                int sumC = a.c() + b.c();
                Point c3 = new Point((sumR - dc) / 2, (sumC + dr) / 2);
                Point c4 = new Point((sumR + dc) / 2, (sumC - dr) / 2);
                if (trees.contains(c3) && trees.contains(c4)) {
                    matches++;
                }
            }
        }
        return matches / 2;
    }

    public static void main(String[] args) throws IOException {
        Path inputPath = Path.of("large_input_day3_2026.txt");
        List<String> grid = Files.readAllLines(inputPath).stream()
                .filter(line -> !line.isBlank())
                .toList();
        int totalSquares = countAllSquares(grid);
        System.out.println("Total squares: " + totalSquares);
    }
}

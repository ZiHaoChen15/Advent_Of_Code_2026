package AoC_2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class AoC_2026_day4part1 {

    public static int minInstructions(String barcode) {
        int n = barcode.length();
        for (int p = 1; p <= n; p++) {
            boolean valid = true;
            for (int offset = 0; offset < p; offset++) {
                char seen = 0;
                for (int i = offset; i < n; i += p) {
                    char ch = barcode.charAt(i);
                    if (ch == '?') {
                        continue;
                    }
                    if (seen == 0) {
                        seen = ch;
                    } else if (seen != ch) {
                        valid = false;
                        break;
                    }
                }
                if (!valid) {
                    break;
                }
            }
            if (valid) {
                return p;
            }
        }
        return n;
    }

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("large_input_day4_2026.txt"));
        int instruTotal = 0;

        for (String line : lines) {
            instruTotal += minInstructions(line);
        }

        System.out.println(instruTotal);
    }
}
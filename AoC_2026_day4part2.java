package AoC_2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class AoC_2026_day4part2 {

    public static int minInstructionsBitset(String barcode) {
        int n = barcode.length();
        if (n <= 1) {
            return n;
        }

        BitSet known = new BitSet(n);
        Map<Character, BitSet> charMasks = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = barcode.charAt(i);
            if (ch != '?') {
                known.set(i);
                charMasks.computeIfAbsent(ch, k -> new BitSet(n)).set(i);
            }
        }

        Map<Character, BitSet> otherKnownMasks = new HashMap<>();
        for (Map.Entry<Character, BitSet> entry : charMasks.entrySet()) {
            BitSet otherKnown = (BitSet) known.clone();
            otherKnown.andNot(entry.getValue());
            otherKnownMasks.put(entry.getKey(), otherKnown);
        }

        for (int p = 1; p <= n / 2; p++) {
            boolean valid = true;
            for (Map.Entry<Character, BitSet> entry : charMasks.entrySet()) {
                char ch = entry.getKey();
                BitSet mask = entry.getValue();
                BitSet otherKnown = otherKnownMasks.get(ch);
                BitSet shifted = mask.get(p, n);

                if (shifted.intersects(otherKnown)) {
                    valid = false;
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
        String raw = Files.readString(Path.of("large_input_day4_2026.txt"));
        String combinedBarcode = raw.replaceAll("\\R", "");

        int result = minInstructionsBitset(combinedBarcode);
        System.out.println("Shortest period: " + result);
    }
}
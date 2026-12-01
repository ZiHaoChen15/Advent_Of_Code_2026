package AoC_2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class AoC_2026_day1part1 {
    public static void main(String[] args) throws IOException {
        List<String> items = Files.readAllLines(Path.of("large_input_day1_2026.txt"));
        List<String> values = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        for (String line : items) {
            int index = values.indexOf(line);
            if (index == -1) {
                values.add(line);
                counts.add(1);
            } else {
                counts.set(index, counts.get(index) + 1);
            }
        }
// mV is most counted value, mC is the actual count for that value.
// sV is second most counted value, sV is the actual count.
// tC is the third most counted value, tC is the actual count.
        String mV = null;
        int mC = 0;
        String sV = null;
        int sC = 0;
        String tV = null;
        int tC = 0;

        for (int count = 0; count < values.size(); count++) {
// cV is the value currently in iteration.
// cCount is the count of the value in iteration. I don't want to do cC cuz I dislike the double c, personal preferrence.
            String cV = values.get(count);
            int cCount = counts.get(count);

            if (cCount > mC) {
                tV = sV;
                tC = sC;
                sV = mV;
                sC = mC;
                mV = cV;
                mC = cCount;
            } else if (cCount > sC) {
                tV = sV;
                tC = sC;
                sV = cV;
                sC = cCount;
            } else if (cCount > tC) {
                tV = cV;
                tC = cCount;
            }
        }

        System.out.println(mV + " appeared " + mC + " times");
        System.out.println(sV + " appeared " + sC + " times");
        System.out.println(tV + " appeared " + tC + " times");
    }
}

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

        String mCommonVal = null;
        int mCCount = 0;
        String sCommonVal = null;
        int sCCount = 0;
        String tCommonVal = null;
        int tCCount = 0;

        for (int count = 0; count < values.size(); count++) {
            String currentVal = values.get(count);
            int currentCount = counts.get(count);

            if (currentCount > mCCount) {
                tCommonVal = sCommonVal;
                tCCount = sCCount;
                sCommonVal = mCommonVal;
                sCCount = mCCount;
                mCommonVal = currentVal;
                mCCount = currentCount;
            } else if (currentCount > sCCount) {
                tCommonVal = sCommonVal;
                tCCount = sCCount;
                sCommonVal = currentVal;
                sCCount = currentCount;
            } else if (currentCount > tCCount) {
                tCommonVal = currentVal;
                tCCount = currentCount;
            }
        }

        System.out.println(mCommonVal + " appeared " + mCCount + " times");
        System.out.println(sCommonVal + " appeared " + sCCount + " times");
        System.out.println(tCommonVal + " appeared " + tCCount + " times");
    }
}

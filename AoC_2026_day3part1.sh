#!/bin/bash

awk '{
    row[NR] = $0
    if (length($0) > cols) cols = length($0)
}
END {
    for (r = 1; r <= NR; r++) {
        for (c = 1; c <= cols; c++) {
            if (substr(row[r], c, 1) != "#") continue
            for (d = 1; r + d <= NR && c + d <= cols; d++) {
                if (substr(row[r], c + d, 1) == "#" &&
                    substr(row[r + d], c, 1) == "#" &&
                    substr(row[r + d], c + d, 1) == "#") {
                    total++
                }
            }
        }
    }
    print total + 0
}' large_input_day3.txt

# Notes:
# Create a 2D grid with awk.
# Literate through every "#" to pick a corner.
# Use if-statements to check for other corners.
# print the result using awk.

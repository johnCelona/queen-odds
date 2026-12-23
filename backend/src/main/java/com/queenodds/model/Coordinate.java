package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Coordinate {
    private int x;  // 0-7 (a-h)
    private int y;  // 0-7 (1-8, where 0 = rank 1, 7 = rank 8)

    public static Coordinate fromNotation(String notation) {
        // Convert "e2" to Coordinate(4, 1)
        if (notation == null || notation.length() != 2) {
            return null;
        }
        int x = notation.charAt(0) - 'a'; // 'a' = 0, 'b' = 1, ..., 'h' = 7
        int y = Character.getNumericValue(notation.charAt(1)) - 1; // '1' = 0, '2' = 1, ..., '8' = 7

        if (x < 0 || x > 7 || y < 0 || y > 7) {
            return null;
        }
        return new Coordinate(x, y);
    }

    public String toNotation() {
        // Convert Coordinate(4, 1) to "e2"
        char file = (char) ('a' + x);
        int rank = y + 1;
        return "" + file + rank;
    }

    public boolean isValid() {
        return x >= 0 && x <= 7 && y >= 0 && y <= 7;
    }

    public boolean equals(Coordinate other) {
        return this.x == other.x && this.y == other.y;
    }
}

package com.queenodds.model;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {
    public Queen(boolean isWhite, String position) {
        super(PieceType.QUEEN, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        List<String> legalMoves = new ArrayList<>();

        if (this.getPosition() == null) {
            return legalMoves;
        }

        Coordinate current = Coordinate.fromNotation(this.getPosition());
        if (current == null) {
            return legalMoves;
        }

        // Queen moves: combination of rook and bishop (8 directions: horizontal, vertical, diagonal)
        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1},      // Rook-like (horizontal/vertical)
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}     // Bishop-like (diagonal)
        };

        for (int[] dir : directions) {
            int x = current.getX() + dir[0];
            int y = current.getY() + dir[1];

            while (true) {
                Coordinate dest = new Coordinate(x, y);
                if (!dest.isValid()) {
                    break;
                }

                String destNotation = dest.toNotation();

                if (board.isEmptySquare(destNotation)) {
                    legalMoves.add(destNotation);
                } else if (board.isOpponentPiece(destNotation, this.isWhite())) {
                    legalMoves.add(destNotation); // Can capture
                    break; // Stop after capture
                } else {
                    break; // Own piece blocks path
                }

                x += dir[0];
                y += dir[1];
            }
        }

        return legalMoves;
    }
}

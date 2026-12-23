package com.queenodds.model;

import java.util.ArrayList;
import java.util.List;

public class Bishop extends Piece {
    public Bishop(boolean isWhite, String position) {
        super(PieceType.BISHOP, isWhite, position);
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

        // Bishop moves: diagonals (all 4 diagonal directions)
        int[][] directions = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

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

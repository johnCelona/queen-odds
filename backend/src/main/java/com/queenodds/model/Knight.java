package com.queenodds.model;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {
    public Knight(boolean isWhite, String position) {
        super(PieceType.KNIGHT, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        // TODO: Implement knight movement (L-shape: 2 squares in one direction, 1 in perpendicular)
        // Knight can jump over pieces
        // All 8 possible knight moves: (+2,+1), (+2,-1), (-2,+1), (-2,-1), (+1,+2), (+1,-2), (-1,+2), (-1,-2)
        List<String> legalMoves = new ArrayList<>();

        if (this.getPosition() == null) {
            return legalMoves; // Captured piece has no legal moves
        }

        Coordinate current = Coordinate.fromNotation(this.getPosition());
        if (current == null) {
            return legalMoves;
        }

        // All 8 possible knight move offsets
        int[][] knightMoves = {
            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
        };

        for (int[] move : knightMoves) {
            int newX = current.getX() + move[0];
            int newY = current.getY() + move[1];

            Coordinate destination = new Coordinate(newX, newY);
            if (destination.isValid()) {
                String destNotation = destination.toNotation();

                // Can move if destination is empty or has opponent piece
                if (board.isEmptySquare(destNotation) || board.isOpponentPiece(destNotation, this.isWhite())) {
                    legalMoves.add(destNotation);
                }
                // Cannot move if own piece is there (filtered out)
            }
        }

        return legalMoves;
    }
}

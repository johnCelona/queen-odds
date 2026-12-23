package com.queenodds.model;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece {
    private boolean hasMovedEver = false;  // Track for castling rights

    public King(boolean isWhite, String position) {
        super(PieceType.KING, isWhite, position);
    }

    public boolean hasMovedEver() {
        return hasMovedEver;
    }

    public void setMovedEver() {
        this.hasMovedEver = true;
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

        // King moves: 1 square in any direction (8 directions)
        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        };

        for (int[] dir : directions) {
            int newX = current.getX() + dir[0];
            int newY = current.getY() + dir[1];

            Coordinate destination = new Coordinate(newX, newY);
            if (destination.isValid()) {
                String destNotation = destination.toNotation();

                // Can move if destination is empty or has opponent piece
                if (board.isEmptySquare(destNotation) || board.isOpponentPiece(destNotation, this.isWhite())) {
                    // King cannot move into check (destination square cannot be under attack)
                    if (!board.isSquareAttacked(destNotation, !this.isWhite())) {
                        legalMoves.add(destNotation);
                    }
                }
        }

        // Castling: check kingside and queenside
        if (!this.hasMovedEver() && !board.isCheck(this.isWhite())) {
            int rank = this.isWhite() ? 0 : 7; // White on rank 1, black on rank 8 (0-indexed)

            // Kingside castling (O-O): king to g-file, rook from h-file
            String kingsideRookPos = new Coordinate(7, rank).toNotation();
            Piece kingsideRook = board.getPieceAt(kingsideRookPos);
            if (kingsideRook instanceof Rook && !((Rook) kingsideRook).hasMovedEver()) {
                // Check path clear between king (e-file = x:4) and rook (h-file = x:7)
                if (board.isPathClear(this.getPosition(), kingsideRookPos)) {
                    // Check intermediate square (f-file = x:5) is not under attack
                    String intermediateSquare = new Coordinate(5, rank).toNotation();
                    if (!board.isSquareAttacked(intermediateSquare, !this.isWhite())) {
                        // Castling destination: g-file (x:6)
                        String castlingDest = new Coordinate(6, rank).toNotation();
                        legalMoves.add(castlingDest);
                    }
                }
            }

            // Queenside castling (O-O-O): king to c-file, rook from a-file
            String queensideRookPos = new Coordinate(0, rank).toNotation();
            Piece queensideRook = board.getPieceAt(queensideRookPos);
            if (queensideRook instanceof Rook && !((Rook) queensideRook).hasMovedEver()) {
                // Check path clear between king (e-file = x:4) and rook (a-file = x:0)
                if (board.isPathClear(this.getPosition(), queensideRookPos)) {
                    // Check intermediate square (d-file = x:3) is not under attack
                    String intermediateSquare = new Coordinate(3, rank).toNotation();
                    if (!board.isSquareAttacked(intermediateSquare, !this.isWhite())) {
                        // Castling destination: c-file (x:2)
                        String castlingDest = new Coordinate(2, rank).toNotation();
                        legalMoves.add(castlingDest);
                    }
                }
            }
            }
        }

        return legalMoves;
    }
}

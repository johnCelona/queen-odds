package com.queenodds.model;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {
    public Pawn(boolean isWhite, String position) {
        super(PieceType.PAWN, isWhite, position);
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

        // Pawn direction: white moves up (dy=+1), black moves down (dy=-1)
        int direction = this.isWhite() ? 1 : -1;

        // Forward movement (1 square)
        int forwardY = current.getY() + direction;
        if (forwardY >= 0 && forwardY <= 7) {
            String forwardSquare = new Coordinate(current.getX(), forwardY).toNotation();
            if (board.isEmptySquare(forwardSquare)) {
                // Check for promotion (white reaching rank 8, black reaching rank 1)
                int promotionRank = this.isWhite() ? 7 : 0; // 0-indexed
                if (forwardY == promotionRank) {
                    // Add all 4 promotion moves
                    legalMoves.add(forwardSquare + "=Q");
                    legalMoves.add(forwardSquare + "=R");
                    legalMoves.add(forwardSquare + "=B");
                    legalMoves.add(forwardSquare + "=N");
                } else {
                    legalMoves.add(forwardSquare);

                    // Double move on first move (white from rank 2, black from rank 7)
                    int startRank = this.isWhite() ? 1 : 6; // 0-indexed
                    if (current.getY() == startRank) {
                        int doubleForwardY = current.getY() + (2 * direction);
                        String doubleForwardSquare = new Coordinate(current.getX(), doubleForwardY).toNotation();
                        if (board.isEmptySquare(doubleForwardSquare)) {
                            legalMoves.add(doubleForwardSquare);
                        }
                    }
                }
            }
        }

        // Diagonal captures
        int[] captureX = {current.getX() - 1, current.getX() + 1};
        for (int captureXPos : captureX) {
            int captureY = current.getY() + direction;
            if (captureXPos >= 0 && captureXPos <= 7 && captureY >= 0 && captureY <= 7) {
                String captureSquare = new Coordinate(captureXPos, captureY).toNotation();
                if (board.isOpponentPiece(captureSquare, this.isWhite())) {
                    // Check for promotion on capture
                    int promotionRank = this.isWhite() ? 7 : 0;
                    if (captureY == promotionRank) {
                        // Add all 4 promotion captures (using x notation)
                        char captureFile = (char) ('a' + current.getX());
                        legalMoves.add(captureFile + "x" + captureSquare + "=Q");
                        legalMoves.add(captureFile + "x" + captureSquare + "=R");
                        legalMoves.add(captureFile + "x" + captureSquare + "=B");
                        legalMoves.add(captureFile + "x" + captureSquare + "=N");
                    } else {
                        legalMoves.add(captureSquare);
                    }
                }
            }
        }

        // En passant: check if pawn is on the right rank and opponent pawn just moved 2 squares adjacent
        int enPassantRank = this.isWhite() ? 4 : 3; // Rank 5 for white (y=4), rank 4 for black (y=3)
        if (current.getY() == enPassantRank) {
            Move lastMove = board.getLastMove();
            if (lastMove != null && lastMove.getMovedPiece() == PieceType.PAWN) {
                Coordinate lastMoveFrom = Coordinate.fromNotation(lastMove.getFromPosition());
                Coordinate lastMoveTo = Coordinate.fromNotation(lastMove.getToPosition());

                if (lastMoveFrom != null && lastMoveTo != null) {
                    int startRank = this.isWhite() ? 6 : 1; // Rank 7 for white, rank 2 for black (opponent's starting rank)

                    // Check if pawn moved 2 squares from starting rank to current rank
                    if (lastMoveFrom.getY() == startRank && lastMoveTo.getY() == enPassantRank) {
                        // Check if the pawn is adjacent (left or right)
                        if (Math.abs(lastMoveTo.getX() - current.getX()) == 1) {
                            // En passant is legal: capture at the intermediate square
                            String enPassantSquare = new Coordinate(lastMoveTo.getX(), current.getY()).toNotation();
                            legalMoves.add(enPassantSquare);
                        }
                    }
                }
            }
        }


        return legalMoves;
    }
}

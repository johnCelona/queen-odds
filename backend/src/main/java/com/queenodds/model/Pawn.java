package com.queenodds.model;

public class Pawn extends Piece {
    public Pawn(boolean isWhite, String position) {
        super(PieceType.PAWN, isWhite, position);
    }

    @Override
    public boolean isLegalMove(String fromPosition, String toPosition, Board board) {
        // TODO: Implement pawn movement rules
        // - 1 square forward (2 squares if first move)
        // - Diagonal capture only
        // - En passant (later)
        // - Promotion (later)
        return false;
    }
}

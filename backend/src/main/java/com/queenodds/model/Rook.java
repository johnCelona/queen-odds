package com.queenodds.model;

public class Rook extends Piece {
    public Rook(boolean isWhite, String position) {
        super(PieceType.ROOK, isWhite, position);
    }

    @Override
    public boolean isLegalMove(String fromPosition, String toPosition, Board board) {
        // TODO: Implement rook movement (horizontal/vertical only)
        return false;
    }
}

package com.queenodds.model;

public class Bishop extends Piece {
    public Bishop(boolean isWhite, String position) {
        super(PieceType.BISHOP, isWhite, position);
    }

    @Override
    public boolean isLegalMove(String fromPosition, String toPosition, Board board) {
        // TODO: Implement bishop movement (diagonal only)
        return false;
    }
}

package com.queenodds.model;

public class King extends Piece {
    public King(boolean isWhite, String position) {
        super(PieceType.KING, isWhite, position);
    }

    @Override
    public boolean isLegalMove(String fromPosition, String toPosition, Board board) {
        // TODO: Implement king movement (1 square in any direction)
        // Also handle castling (later)
        return false;
    }
}

package com.queenodds.model;

public class Queen extends Piece {
    public Queen(boolean isWhite, String position) {
        super(PieceType.QUEEN, isWhite, position);
    }

    @Override
    public boolean isLegalMove(String fromPosition, String toPosition, Board board) {
        // TODO: Implement queen movement (combination of rook and bishop: horizontal, vertical, diagonal)
        return false;
    }
}

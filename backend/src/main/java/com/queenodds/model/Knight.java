package com.queenodds.model;

public class Knight extends Piece {
    public Knight(boolean isWhite, String position) {
        super(PieceType.KNIGHT, isWhite, position);
    }

    @Override
    public boolean isLegalMove(String fromPosition, String toPosition, Board board) {
        // TODO: Implement knight movement (L-shape: 2 squares in one direction, 1 in perpendicular)
        return false;
    }
}

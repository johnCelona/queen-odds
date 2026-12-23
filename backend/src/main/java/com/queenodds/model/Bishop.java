package com.queenodds.model;

import java.util.List;

public class Bishop extends Piece {
    public Bishop(boolean isWhite, String position) {
        super(PieceType.BISHOP, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        // TODO: Implement bishop movement (diagonal only)
        return List.of();
    }
}

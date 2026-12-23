package com.queenodds.model;

import java.util.List;

public class Rook extends Piece {
    public Rook(boolean isWhite, String position) {
        super(PieceType.ROOK, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        // TODO: Implement rook movement (horizontal/vertical only)
        return List.of();
    }
}

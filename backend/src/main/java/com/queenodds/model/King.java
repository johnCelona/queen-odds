package com.queenodds.model;

import java.util.List;

public class King extends Piece {
    public King(boolean isWhite, String position) {
        super(PieceType.KING, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        // TODO: Implement king movement (1 square in any direction)
        // Also handle castling (later)
        return List.of();
    }
}

package com.queenodds.model;

import java.util.List;

public class Queen extends Piece {
    public Queen(boolean isWhite, String position) {
        super(PieceType.QUEEN, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        // TODO: Implement queen movement (combination of rook and bishop: horizontal, vertical, diagonal)
        return List.of();
    }
}

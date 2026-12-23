package com.queenodds.model;

import java.util.List;

public class Pawn extends Piece {
    public Pawn(boolean isWhite, String position) {
        super(PieceType.PAWN, isWhite, position);
    }

    @Override
    public List<String> getLegalMoves(Board board) {
        // TODO: Implement pawn movement rules
        // - 1 square forward (2 squares if first move)
        // - Diagonal capture only
        // - En passant (later)
        // - Promotion (later)
        return List.of();
    }
}

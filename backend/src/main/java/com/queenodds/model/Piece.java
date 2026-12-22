package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Piece {
    private PieceType type;
    private boolean isWhite;  // true = white, false = black
    private String position;   // e.g., "e2" - null if captured
    private boolean hasMoved;  // tracks if piece has moved (useful for castling, pawn double move)

    public Piece(PieceType type, boolean isWhite, String position) {
        this.type = type;
        this.isWhite = isWhite;
        this.position = position;
        this.hasMoved = false;
    }

    public void moveTo(String newPosition) {
        this.position = newPosition;
        this.hasMoved = true;
    }

    public void capture() {
        this.position = null;
    }

    public abstract boolean isLegalMove(String fromPosition, String toPosition, Board board);
}

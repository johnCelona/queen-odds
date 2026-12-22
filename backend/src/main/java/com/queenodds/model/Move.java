package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Move {
    private String notation;           // Standard algebraic notation (e.g., "e4", "Nf3", "O-O")
    private String fromPosition;       // e.g., "e2"
    private String toPosition;         // e.g., "e4"
    private PieceType movedPiece;      // Type of piece that moved
    private PieceType capturedPiece;   // Type of piece captured (null if no capture)
    private long timestamp;            // When this move was made

    private Move previous;             // Doubly linked list: pointer to previous move
    private Move next;                 // Doubly linked list: pointer to next move

    public Move(String notation, String fromPosition, String toPosition, PieceType movedPiece) {
        this.notation = notation;
        this.fromPosition = fromPosition;
        this.toPosition = toPosition;
        this.movedPiece = movedPiece;
        this.capturedPiece = null;
        this.timestamp = System.currentTimeMillis();
        this.previous = null;
        this.next = null;
    }
}

package com.queenodds.model;

public enum GameStateEnum {
    NORMAL,      // Game continues normally
    CHECK,       // King is in check but has legal moves
    CHECKMATE,   // King is in check with no legal moves - opponent wins
    STALEMATE    // No legal moves but king is not in check - draw
}

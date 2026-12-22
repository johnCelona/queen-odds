package com.queenodds.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashMap;
import java.util.Map;

@Data
@NoArgsConstructor
public class Board {
    private Piece[][] board;           // 8x8 board with Piece objects
    private Move moveHistory;          // Head of doubly linked list
    private Move currentMove;          // Current position in move history
    private Map<String, Piece> pieces; // Track all pieces by position
    private GameStateEnum gameState;   // Current game state (NORMAL, CHECK, CHECKMATE, STALEMATE)
    private boolean isWhiteTurn;       // Whose turn it is

    public Board() {
        this.board = new Piece[8][8];
        this.pieces = new HashMap<>();
        this.gameState = GameStateEnum.NORMAL;
        this.isWhiteTurn = true;
        this.moveHistory = null;
        this.currentMove = null;
    }

    public void setDefaultBoard() {
        // TODO: Create all pieces and place them in standard starting positions
        // - White: pawns on rank 2, other pieces on rank 1
        // - Black: pawns on rank 7, other pieces on rank 8
        // Store references in both board[][] and pieces map
    }

    public void makeMove(String fromPosition, String toPosition) {
        // TODO: Validate move, update board, record in move history
        // 1. Check if move is legal using isLegalMove()
        // 2. Update piece positions
        // 3. Handle captures
        // 4. Add move to doubly linked list
        // 5. Switch turns
        // 6. Update game state (check for check/checkmate/stalemate)
    }

    public boolean isLegalMove(String fromPosition, String toPosition, boolean isWhiteMoving) {
        // TODO: Determine if a move is legal
        // 1. Check if piece exists at fromPosition
        // 2. Check if it's the right color's turn
        // 3. Check if destination is valid (not occupied by own piece)
        // 4. Use piece-specific isLegalMove() method
        // 5. Check if move leaves king in check
        return false;
    }

    public GameStateEnum getGameState(boolean isWhiteMoving) {
        // TODO: Determine current game state
        // 1. Check if king is in check
        // 2. Check if there are any legal moves
        // 3. Return CHECKMATE, STALEMATE, CHECK, or NORMAL
        return gameState;
    }

    public void goToMove(Move targetMove) {
        // TODO: Navigate doubly linked list to a specific move
        // Reconstruct board state from start through that move
    }

    public void goForward() {
        // TODO: Move forward one move in history
        if (currentMove != null && currentMove.getNext() != null) {
            currentMove = currentMove.getNext();
            // Reconstruct board state
        }
    }

    public void goBackward() {
        // TODO: Move backward one move in history
        if (currentMove != null && currentMove.getPrevious() != null) {
            currentMove = currentMove.getPrevious();
            // Reconstruct board state
        }
    }

    public void reconstructBoardFromStart() {
        // TODO: Replay all moves from start to current position
        // Clear board, set default, replay each move
    }

    private Piece getPieceAt(String position) {
        // TODO: Get piece at a given position (e.g., "e2")
        return pieces.get(position);
    }

    private boolean isPositionUnderAttack(String position, boolean byWhite) {
        // TODO: Check if a position is attacked by opponent
        // Used to check if king is in check
        return false;
    }

    private boolean hasLegalMoves(boolean isWhite) {
        // TODO: Check if a player has any legal moves
        // Iterate through all pieces, check if any have legal moves
        return false;
    }
}

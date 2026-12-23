package com.queenodds.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
public class Board {
    private Map<String, Piece> pieces; // Single source of truth: position → Piece (null/absent = empty square)
    private Move moveHistory;          // Head of doubly linked list
    private Move currentMove;          // Current position in move history
    private GameStateEnum gameState;   // Current game state (NORMAL, CHECK, CHECKMATE, STALEMATE)
    private boolean isWhiteTurn;       // Whose turn it is

    public Board() {
        this.pieces = new HashMap<>();
        this.gameState = GameStateEnum.NORMAL;
        this.isWhiteTurn = true;
        this.moveHistory = null;
        this.currentMove = null;
    }

    public Board(Map<String, Piece> boardState) {
        this.pieces = new HashMap<>(boardState);  // Clone the map
        this.gameState = GameStateEnum.NORMAL;
        this.isWhiteTurn = true;
        this.moveHistory = null;
        this.currentMove = null;
    }

    public void setDefaultBoard() {
        // TODO: Create all pieces and place them in standard starting positions
        // - White: pawns on rank 2, other pieces on rank 1
        // - Black: pawns on rank 7, other pieces on rank 8
        // Store references in pieces map (position string → Piece)
    }

    public boolean attemptMove(String fromPosition, String toPosition, boolean isWhiteMoving) {
        // TODO: Handle user move attempt - validate and execute if legal
        // 1. Check if it's the right player's turn
        // 2. Check if move is legal
        // 3. If legal: execute move, record in history, switch turns
        // 4. If illegal: reject with false
        if (isWhiteMoving != isWhiteTurn) {
            return false; // Wrong player's turn
        }

        if (!isLegalMove(fromPosition, toPosition, isWhiteMoving)) {
            return false; // Move is illegal
        }

        // TODO: Execute the move
        makeMove(fromPosition, toPosition);
        return true;
    }

    private void makeMove(String fromPosition, String toPosition) {
        // TODO: Execute a legal move - update board, history, turn, game state
        // 1. Update piece position
        // 2. Handle captures (if piece at toPosition)
        // 3. Add move to doubly linked list (record in algebraic notation)
        // 4. Switch turns
        // 5. Update game state (check for check/checkmate/stalemate)
    }

    public boolean isLegalMove(String fromPosition, String toPosition, boolean isWhiteMoving) {
        // TODO: Determine if a move is legal
        // 1. Check if piece exists at fromPosition
        // 2. Check if it's the right color's turn
        // 3. Get piece's legal moves using getLegalMoves()
        // 4. Check if toPosition is in that list
        // 5. Check if move leaves king in check
        Piece piece = getPieceAt(fromPosition);
        if (piece == null || piece.isWhite() != isWhiteMoving) {
            return false;
        }

        List<String> legalMoves = piece.getLegalMoves(this);
        return legalMoves.contains(toPosition);
    }

    public GameStateEnum getGameState(boolean isWhiteMoving) {
        if (isCheck(isWhiteMoving)) {
            if (hasLegalMoves(isWhiteMoving)) {
                return GameStateEnum.CHECK;
            } else {
                return GameStateEnum.CHECKMATE;
            }
        } else {
            if (hasLegalMoves(isWhiteMoving)) {
                return GameStateEnum.NORMAL;
            } else {
                return GameStateEnum.STALEMATE;
            }
        }
    }

    private boolean isCheck(boolean forWhite) {
        // TODO: Determine if a player's king is currently under attack
        // 1. Find the king for this color
        // 2. Check if any opponent piece can capture it (using canCapture)
        // 3. Return true if king is under attack
        return false;
    }

    public List<String> getLegalMovesForPlayer(boolean isWhite) {
        // TODO: Get all legal moves available to a player this turn
        // 1. Find all pieces of this color in pieces map
        // 2. For each piece:
        //    - Check if isPinned()
        //    - If pinned: skip (no legal moves)
        //    - If not pinned: add piece.getLegalMoves(this) to list
        // 3. Return combined list of all legal moves
        return List.of();
    }

    public List<String> getLegalMovesForPiece(Piece piece) {
        // TODO: Get legal moves for a specific piece (handles pinning)
        // 1. Check if piece is pinned
        // 2. If pinned: return empty list
        // 3. If not pinned: return piece.getLegalMoves(this)
        if (isPinned(piece, piece.isWhite())) {
            return List.of();
        }
        return piece.getLegalMoves(this);
    }

    private boolean hasLegalMoves(boolean forWhite) {
        // TODO: Determine if a player has any legal moves available
        // 1. Use getLegalMovesForPlayer(forWhite)
        // 2. Return true if list is not empty
        return !getLegalMovesForPlayer(forWhite).isEmpty();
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

    public Piece getPieceAt(String position) {
        // Get piece at a given position (e.g., "e2"), or null if empty
        return pieces.get(position);
    }

    public Move getLastMove() {
        // Get the most recent move made (last in move history)
        return currentMove;
    }

    public boolean isOwnPiece(String position, boolean isWhite) {
        // Check if position has a piece of the same color
        Piece piece = getPieceAt(position);
        return piece != null && piece.isWhite() == isWhite;
    }

    public boolean isOpponentPiece(String position, boolean isWhite) {
        // Check if position has an opponent's piece (capturable)
        Piece piece = getPieceAt(position);
        return piece != null && piece.isWhite() != isWhite;
    }

    public boolean isEmptySquare(String position) {
        // Check if position is empty
        return getPieceAt(position) == null;
    }

    public boolean isPathClear(String fromNotation, String toNotation) {
        // Check if path between two squares is clear (for rook/bishop/queen)
        // Returns false if any piece blocks the path (not including destination)
        Coordinate from = Coordinate.fromNotation(fromNotation);
        Coordinate to = Coordinate.fromNotation(toNotation);

        if (from == null || to == null) {
            return false;
        }

        int dx = Integer.compare(to.getX(), from.getX()); // -1, 0, or 1
        int dy = Integer.compare(to.getY(), from.getY()); // -1, 0, or 1

        // Move step by step from source toward destination (excluding both endpoints)
        int x = from.getX() + dx;
        int y = from.getY() + dy;

        while (x != to.getX() || y != to.getY()) {
            String checkSquare = new Coordinate(x, y).toNotation();
            if (!isEmptySquare(checkSquare)) {
                return false; // Path is blocked
            }
            x += dx;
            y += dy;
        }

        return true; // Path is clear
    }

    private boolean canCapture(String fromPosition, String toPosition) {
        // TODO: Determine if piece at fromPosition can legally capture at toPosition
        // 1. Get piece at fromPosition
        // 2. Check if there's an opponent piece at toPosition
        // 3. Check if piece's isLegalMove() allows this capture
        // 4. Return true/false (handles blocking pieces, etc.)
        return false;
    }

    public boolean isSquareAttacked(String position, boolean byWhite) {
        // Determine if any piece of a given color can attack this square
        // 1. Iterate through all pieces of that color
        // 2. For each piece, get its legal moves
        // 3. If destination is in legal moves, square is attacked
        for (Piece piece : pieces.values()) {
            if (piece.isWhite() == byWhite && piece.getPosition() != null) {
                List<String> moves = piece.getLegalMoves(this);
                if (moves.contains(position)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isPinned(Piece piece, boolean isWhite) {
        // Determine if a piece is pinned (moving it exposes king to check)
        Map<String, Piece> boardCopy = copyBoardWithoutPiece(piece);
        Board hypotheticalBoard = new Board(boardCopy);
        return hypotheticalBoard.isCheck(isWhite);
    }

    private Map<String, Piece> copyBoardWithoutPiece(Piece piece) {
        // Create a copy of the pieces map and remove the specified piece
        Map<String, Piece> boardCopy = new HashMap<>(pieces);
        boardCopy.remove(piece.getPosition());
        return boardCopy;
    }
}

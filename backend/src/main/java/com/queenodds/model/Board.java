package com.queenodds.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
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
        pieces.clear();

        // White back rank (rank 1)
        pieces.put("a1", new Rook(true, "a1"));
        pieces.put("b1", new Knight(true, "b1"));
        pieces.put("c1", new Bishop(true, "c1"));
        pieces.put("d1", new Queen(true, "d1"));
        pieces.put("e1", new King(true, "e1"));
        pieces.put("f1", new Bishop(true, "f1"));
        pieces.put("g1", new Knight(true, "g1"));
        pieces.put("h1", new Rook(true, "h1"));

        // White pawns (rank 2)
        for (int x = 0; x < 8; x++) {
            String position = new Coordinate(x, 1).toNotation();
            pieces.put(position, new Pawn(true, position));
        }

        // Black pawns (rank 7)
        for (int x = 0; x < 8; x++) {
            String position = new Coordinate(x, 6).toNotation();
            pieces.put(position, new Pawn(false, position));
        }

        // Black back rank (rank 8)
        pieces.put("a8", new Rook(false, "a8"));
        pieces.put("b8", new Knight(false, "b8"));
        pieces.put("c8", new Bishop(false, "c8"));
        pieces.put("d8", new Queen(false, "d8"));
        pieces.put("e8", new King(false, "e8"));
        pieces.put("f8", new Bishop(false, "f8"));
        pieces.put("g8", new Knight(false, "g8"));
        pieces.put("h8", new Rook(false, "h8"));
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
        Piece movingPiece = getPieceAt(fromPosition);
        if (movingPiece == null) {
            return;
        }

        // 1. Handle special moves first (before updating position)
        boolean isPromotion = false;
        PieceType promotionType = null;

        // Check for pawn promotion
        if (movingPiece.getType() == PieceType.PAWN) {
            Coordinate dest = Coordinate.fromNotation(toPosition);
            int promotionRank = movingPiece.isWhite() ? 7 : 0;
            if (dest != null && dest.getY() == promotionRank) {
                isPromotion = true;
                // Extract promotion piece from legal moves notation (e.g., "e8=Q" or "exd8=Q")
                List<String> legalMoves = movingPiece.getLegalMoves(this);
                for (String move : legalMoves) {
                    if (move.contains(toPosition) && move.contains("=")) {
                        char promotedChar = move.charAt(move.length() - 1);
                        promotionType = switch (promotedChar) {
                            case 'Q' -> PieceType.QUEEN;
                            case 'R' -> PieceType.ROOK;
                            case 'B' -> PieceType.BISHOP;
                            case 'N' -> PieceType.KNIGHT;
                            default -> null;
                        };
                        break;
                    }
                }
            }
        }

        // Check for castling
        boolean isCastling = false;
        Rook castlingRook = null;
        String rookFromPosition = null;
        String rookToPosition = null;

        if (movingPiece.getType() == PieceType.KING) {
            Coordinate from = Coordinate.fromNotation(fromPosition);
            Coordinate to = Coordinate.fromNotation(toPosition);
            if (from != null && to != null && Math.abs(to.getX() - from.getX()) == 2) {
                isCastling = true;
                int rank = from.getY();

                if (to.getX() > from.getX()) {
                    // Kingside castling
                    rookFromPosition = new Coordinate(7, rank).toNotation();
                    rookToPosition = new Coordinate(5, rank).toNotation();
                } else {
                    // Queenside castling
                    rookFromPosition = new Coordinate(0, rank).toNotation();
                    rookToPosition = new Coordinate(3, rank).toNotation();
                }

                castlingRook = (Rook) getPieceAt(rookFromPosition);
            }
        }

        // Check for en passant
        boolean isEnPassant = false;
        String capturedPawnPosition = null;
        if (movingPiece.getType() == PieceType.PAWN) {
            Coordinate from = Coordinate.fromNotation(fromPosition);
            Coordinate to = Coordinate.fromNotation(toPosition);
            if (from != null && to != null && Math.abs(to.getX() - from.getX()) == 1) {
                if (isEmptySquare(toPosition)) {
                    isEnPassant = true;
                    capturedPawnPosition = new Coordinate(to.getX(), from.getY()).toNotation();
                }
            }
        }

        // 2. Handle captures (before updating position)
        Piece capturedPiece = getPieceAt(toPosition);
        PieceType capturedPieceType = capturedPiece != null ? capturedPiece.getType() : null;

        if (isEnPassant && capturedPawnPosition != null) {
            capturedPiece = getPieceAt(capturedPawnPosition);
            capturedPieceType = capturedPiece != null ? capturedPiece.getType() : null;
            if (capturedPiece != null) {
                capturedPiece.capture();
                pieces.remove(capturedPawnPosition);
            }
        } else if (capturedPiece != null) {
            capturedPiece.capture();
            pieces.remove(toPosition);
        }

        // 1. Update piece position
        pieces.remove(fromPosition);
        movingPiece.moveTo(toPosition);
        pieces.put(toPosition, movingPiece);

        // Set hasMovedEver for king and rook
        if (movingPiece instanceof King) {
            ((King) movingPiece).setMovedEver();
        } else if (movingPiece instanceof Rook) {
            ((Rook) movingPiece).setMovedEver();
        }

        // Handle castling rook move
        if (isCastling && castlingRook != null) {
            pieces.remove(rookFromPosition);
            castlingRook.moveTo(rookToPosition);
            castlingRook.setMovedEver();
            pieces.put(rookToPosition, castlingRook);
        }

        // Handle pawn promotion
        if (isPromotion && promotionType != null) {
            Piece promotedPiece = switch (promotionType) {
                case QUEEN -> new Queen(movingPiece.isWhite(), toPosition);
                case ROOK -> new Rook(movingPiece.isWhite(), toPosition);
                case BISHOP -> new Bishop(movingPiece.isWhite(), toPosition);
                case KNIGHT -> new Knight(movingPiece.isWhite(), toPosition);
                default -> null;
            };
            if (promotedPiece != null) {
                pieces.put(toPosition, promotedPiece);
            }
        }

        // 3. Add move to doubly linked list (record in algebraic notation)
        Move newMove = new Move(toPosition, fromPosition, toPosition, movingPiece.getType());
        newMove.setCapturedPiece(capturedPieceType);

        if (currentMove != null) {
            currentMove.setNext(newMove);
            newMove.setPrevious(currentMove);
        } else {
            moveHistory = newMove;
        }

        currentMove = newMove;

        // 4. Switch turns
        isWhiteTurn = !isWhiteTurn;

        // 5. Update game state (for the player whose turn it now is)
        gameState = getGameState(isWhiteTurn);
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
        // Find the king for this color
        King king = null;
        for (Piece piece : pieces.values()) {
            if (piece.getType() == PieceType.KING && piece.isWhite() == forWhite) {
                king = (King) piece;
                break;
            }
        }

        if (king == null || king.getPosition() == null) {
            return false; // No king found or king is captured (shouldn't happen)
        }

        // Check if opponent can attack the king's position
        return isSquareAttacked(king.getPosition(), !forWhite);
    }

    public List<String> getLegalMovesForPlayer(boolean isWhite) {
        List<String> allLegalMoves = new ArrayList<>();

        for (Piece piece : pieces.values()) {
            // Only include pieces of the specified color
            if (piece.isWhite() == isWhite) {
                // Check if piece is pinned
                if (!isPinned(piece, isWhite)) {
                    // Add all legal moves for this piece
                    allLegalMoves.addAll(piece.getLegalMoves(this));
                }
            }
        }

        return allLegalMoves;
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

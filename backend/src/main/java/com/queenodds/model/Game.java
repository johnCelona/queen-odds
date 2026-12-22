package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Arrays;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Game {
    private String gameId;
    private String gameMode; // "2player" or "ai"
    private String difficulty; // "500", "1000", "2000" (for AI mode)
    private String status; // "ready", "playing", "completed", "abandoned"
    private String turn; // "white" or "black"
    private String[][] board; // 8x8 chess board representation
    private LocalDateTime createdAt;
    private LocalDateTime lastMoveAt;
    private String winner; // null if game still in progress or drawn
    private int moveCount;

    public void initializeBoard() {
        this.board = new String[8][8];

        // Initialize pieces in standard chess starting positions
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = null;
            }
        }

        // White pieces (bottom, rank 1-2)
        board[7][0] = "wR"; board[7][1] = "wN"; board[7][2] = "wB";
        board[7][3] = "wQ"; board[7][4] = "wK"; board[7][5] = "wB";
        board[7][6] = "wN"; board[7][7] = "wR";
        for (int i = 0; i < 8; i++) {
            board[6][i] = "wP";
        }

        // Black pieces (top, rank 7-8)
        board[0][0] = "bR"; board[0][1] = "bN"; board[0][2] = "bB";
        board[0][3] = "bQ"; board[0][4] = "bK"; board[0][5] = "bB";
        board[0][6] = "bN"; board[0][7] = "bR";
        for (int i = 0; i < 8; i++) {
            board[1][i] = "bP";
        }
    }

    public String[][] getBoardCopy() {
        return Arrays.stream(this.board)
                .map(String[]::clone)
                .toArray(String[][]::new);
    }
}

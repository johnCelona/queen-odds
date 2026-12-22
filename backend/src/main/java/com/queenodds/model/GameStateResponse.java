package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameStateResponse {
    private String gameId;
    private String[][] board;
    private String turn;
    private String status;
    private Map<String, Integer> pieces;
    private LocalDateTime lastMoveAt;
    private String winner;
    private int moveCount;
    private String gameMode;
    private String difficulty;
}

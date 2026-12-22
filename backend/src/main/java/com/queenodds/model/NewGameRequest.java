package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewGameRequest {
    private String gameMode; // "2player" or "ai"
    private String difficulty; // "500", "1000", "2000" (optional for 2player)
}

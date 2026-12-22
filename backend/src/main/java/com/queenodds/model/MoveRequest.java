package com.queenodds.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoveRequest {
    private String from; // e.g., "e2"
    private String to;   // e.g., "e4"
}

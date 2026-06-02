package com.RealMadrid.Futbol.DTO.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerScoreResponseDTO {
    
    private Long playerId;
    private String playerName;
    private Double avgScore;

}

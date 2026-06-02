package com.RealMadrid.Futbol.DTO.ResponseDTO;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LineupResponseDTO {
    
    private Integer weekNumber;
    private List<PlayerScoreResponseDTO> lineup;
}

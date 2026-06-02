package com.RealMadrid.Futbol.DTO.RequestDTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerResultRequestDTO {
    
    @NotNull(message = "El id del jugador es obligatorio")
    private Long playerId;

    @NotNull(message = "La potencia de tiro es obligatoria")
    @Positive(message = "La potencia de tiro debe ser mayor a 0")
    private Double shotPower;

    @NotNull(message = "La velocidad es obligatoria")
    @Positive(message = "La velocidad debe ser mayor a 0")
    private Double speed;

    @NotNull(message = "Los pases son obligatorios")
    @Positive(message = "Los pases deben ser mayor a 0")
    private Integer passes;
}

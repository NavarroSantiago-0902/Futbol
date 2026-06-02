package com.RealMadrid.Futbol.DTO.RequestDTO;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainingRequestDTO {
    
    @NotNull(message = "El número de semana es obligatorio")
    @Positive(message = "El número de semana debe ser mayor a 0")
    private Integer weekNumber;

    @NotNull(message = "El número de sesión es obligatorio")
    @Min(value = 1, message = "El número de sesión mínimo es 1")
    @Max(value = 3, message = "El número de sesión máximo es 3")
    private Integer sessionNumber;

    @NotEmpty(message = "Debe incluir al menos un jugador")
    private List<PlayerResultRequestDTO> results;
}

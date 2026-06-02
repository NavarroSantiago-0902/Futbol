package com.RealMadrid.Futbol.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RealMadrid.Futbol.DTO.RequestDTO.TrainingRequestDTO;
import com.RealMadrid.Futbol.DTO.ResponseDTO.LineupResponseDTO;
import com.RealMadrid.Futbol.Service.TrainingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/trainings")
@RequiredArgsConstructor
@Validated
@Log4j2
public class TrainingController {
    
    private final TrainingService trainingService;

    @PostMapping
        public ResponseEntity<String> saveTraining(
            @Valid @RequestBody TrainingRequestDTO request) {
        trainingService.saveTraining(request);
        return ResponseEntity.ok("Entrenamiento guardado correctamente");
    }
    
    @GetMapping("/lineup")
    public ResponseEntity<LineupResponseDTO> getLineup(
        @RequestParam Integer weekNumber) {
    return ResponseEntity.ok(trainingService.getLineup(weekNumber));
    }

}

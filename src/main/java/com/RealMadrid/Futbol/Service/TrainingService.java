package com.RealMadrid.Futbol.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.RealMadrid.Futbol.DTO.RequestDTO.PlayerResultRequestDTO;
import com.RealMadrid.Futbol.DTO.RequestDTO.TrainingRequestDTO;
import com.RealMadrid.Futbol.DTO.ResponseDTO.LineupResponseDTO;
import com.RealMadrid.Futbol.DTO.ResponseDTO.PlayerScoreResponseDTO;
import com.RealMadrid.Futbol.Entity.Player;
import com.RealMadrid.Futbol.Entity.Training;
import com.RealMadrid.Futbol.Entity.TrainingResult;
import com.RealMadrid.Futbol.Repository.PlayerRepository;
import com.RealMadrid.Futbol.Repository.TrainingRepository;
import com.RealMadrid.Futbol.Repository.TrainingResultRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class TrainingService {
    
    private final TrainingRepository trainingRepository;
    private final TrainingResultRepository trainingResultRepository;
    private final PlayerRepository playerRepository;

    /**
     * Guarda los resultados de una sesión de entrenamiento. Verifica que no exista ya esa sesión, guarda la sesión y luego guarda el resultado de cada jugador.
     * @param request
     */
    public void saveTraining(TrainingRequestDTO request) {

        // Verifica que no exista ya esa sesión en esa semana
        if (trainingRepository.existsByWeekNumberAndSessionNumber(
                request.getWeekNumber(), request.getSessionNumber())) {
            throw new RuntimeException(
                    "Ya existe la sesión " + request.getSessionNumber() +
                    " para la semana " + request.getWeekNumber());
        }

        // Crea y guarda la sesión
        Training training = new Training();
        training.setWeekNumber(request.getWeekNumber());
        training.setSessionNumber(request.getSessionNumber());
        Training savedTraining = trainingRepository.save(training);

        // Guarda el resultado de cada jugador
        for (PlayerResultRequestDTO playerResult : request.getResults()) {
            Player player = playerRepository.findById(playerResult.getPlayerId())
                    .orElseThrow(() -> new RuntimeException(
                            "Jugador no encontrado: " + playerResult.getPlayerId()));

            TrainingResult result = new TrainingResult();
            result.setPlayer(player);
            result.setTraining(savedTraining);
            result.setShotPower(playerResult.getShotPower());
            result.setSpeed(playerResult.getSpeed());
            result.setPasses(playerResult.getPasses());

            trainingResultRepository.save(result);
        }

        log.info("Entrenamiento guardado - semana: " + request.getWeekNumber() +
                " sesión: " + request.getSessionNumber());
    }

    /**
     * Genera la lista de los 5 mejores jugadores de una semana. Verifica que se hayan realizado los 3 entrenamientos, trae todos los resultados, calcula el promedio de score por jugador, ordena y devuelve los top 5.
     * @param weekNumber
     * @return
     */
    public LineupResponseDTO getLineup(Integer weekNumber) {

        // Verifica que se hayan realizado los 3 entrenamientos
        long sessions = trainingRepository.countByWeekNumber(weekNumber);
        if (sessions < 3) {
            throw new RuntimeException(
                    "No hay suficiente información. Entrenamientos registrados: "
                    + sessions + " de 3");
        }

        // Trae todos los resultados de la semana
        List<TrainingResult> results = trainingResultRepository
                .findByTraining_WeekNumber(weekNumber);

        // Agrupa por jugador y calcula el promedio de score
        Map<Player, Double> averages = results.stream()
                .collect(Collectors.groupingBy(
                        TrainingResult::getPlayer,
                        Collectors.averagingDouble(TrainingResult::getScore)
                ));

        /**
         * Ordena segun el score promedio, limita a los 5 mejores y mapea a PlayerScoreResponseDTO. El score se redondea a 2 decimales para mejor presentación.
         */
        List<PlayerScoreResponseDTO> lineup = averages.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .map(entry -> new PlayerScoreResponseDTO(
                        entry.getKey().getId(),
                        entry.getKey().getName(),
                        Math.round(entry.getValue() * 100.0) / 100.0
                ))
                .collect(Collectors.toList());

        log.info("Lineup generado para semana: " + weekNumber);

        return new LineupResponseDTO(weekNumber, lineup);
    }
}

package com.RealMadrid.Futbol.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RealMadrid.Futbol.Entity.Player;
import com.RealMadrid.Futbol.Entity.TrainingResult;

public interface TrainingResultRepository extends JpaRepository<TrainingResult, Long> {
    
    List<TrainingResult> findByPlayer(Player player);
}

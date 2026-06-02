package com.RealMadrid.Futbol.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RealMadrid.Futbol.Entity.TrainingResult;

@Repository
public interface TrainingResultRepository extends JpaRepository<TrainingResult, Long> {
    
List<TrainingResult> findByTraining_WeekNumber(Integer weekNumber);
}

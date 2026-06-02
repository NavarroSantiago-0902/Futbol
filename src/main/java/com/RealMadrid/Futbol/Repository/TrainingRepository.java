package com.RealMadrid.Futbol.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RealMadrid.Futbol.Entity.Training;

@Repository
public interface TrainingRepository extends JpaRepository<Training, Long> {
    long countByWeekNumber(int weekNumber);

    boolean existsByWeekNumberAndSessionNumber(Integer weekNumber, Integer sessionNumber);

}

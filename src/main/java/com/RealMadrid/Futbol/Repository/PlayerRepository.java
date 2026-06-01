package com.RealMadrid.Futbol.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RealMadrid.Futbol.Entity.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {
}

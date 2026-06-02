package com.RealMadrid.Futbol.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_results")
@Data
@NoArgsConstructor
public class TrainingResult {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Potencia de tiro Km/h
     */
    @Column(nullable = false)
    private Double shotPower;

    /**
     * Velocidad Km/h
     */
    @Column(nullable = false)
    private Double speed;

    @Column(nullable = false)
    private int passes;

    @Column(nullable = false)
    private Double score;

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @ManyToOne
    @JoinColumn(name = "training_id", nullable = false)
    private Training training;

    /**
     * Para no calcular el score en el controller o service y hacerlo manual @PrePersist lo calcula automaticamente antes de guardar el registro
     */
    @PrePersist
    public void calcularScore() {
        this.score = (this.shotPower * 0.20)
                   + (this.shotPower * 0.30)
                   + (this.shotPower * 0.50);
    }

}

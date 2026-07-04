package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Partido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String equipoA;
    private String equipoB;
    private String ganador;

    public Partido() {}
    public Partido(String equipoA, String equipoB, String ganador) {
        this.equipoA = equipoA;
        this.equipoB = equipoB;
        this.ganador = ganador;
    }
    public Long getId() { return id; }
    public String getEquipoA() { return equipoA; }
    public String getEquipoB() { return equipoB; }
    public String getGanador() { return ganador; }
}
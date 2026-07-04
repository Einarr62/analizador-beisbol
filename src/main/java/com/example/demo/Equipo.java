package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class Equipo {
    @Id
    private String nombre;

    @Lob // Permite guardar textos muy largos como las fotos en Base64
    private String foto;

    // Constructores, Getters y Setters necesarios para la base de datos
    public Equipo() {}
    public Equipo(String nombre, String foto) {
        this.nombre = nombre;
        this.foto = foto;
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}
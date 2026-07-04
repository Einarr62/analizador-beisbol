package com.example.demo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PartidoRepository extends JpaRepository<Partido, Long> {
    // Esta función buscará automáticamente los partidos donde se hayan enfrentado estos dos equipos
    List<Partido> findByEquipoAAndEquipoBOrEquipoAAndEquipoB(String eqA1, String eqB1, String eqA2, String eqB2);
}
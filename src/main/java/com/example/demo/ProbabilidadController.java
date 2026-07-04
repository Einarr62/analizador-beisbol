package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/equipos")
@CrossOrigin(origins = "*")
public class ProbabilidadController {

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private PartidoRepository partidoRepository;

    @PostMapping("/registrar")
    public Map<String, String> registrarEquipo(@RequestBody Map<String, String> datos) {
        String nombre = datos.get("nombre").trim().toUpperCase();
        String foto = datos.get("foto");

        Equipo equipo = new Equipo(nombre, foto);
        equipoRepository.save(equipo);

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Equipo " + nombre + " guardado permanentemente.");
        return respuesta;
    }

    @GetMapping("/lista")
    public List<Equipo> obtenerEquipos() {
        return equipoRepository.findAll();
    }

    @PostMapping("/registrar-partido")
    public Map<String, String> registrarPartido(@RequestBody Map<String, String> datos) {
        String equipoA = datos.get("equipoA").trim().toUpperCase();
        String equipoB = datos.get("equipoB").trim().toUpperCase();
        String ganador = datos.get("ganador").trim().toUpperCase();

        Partido partido = new Partido(equipoA, equipoB, ganador);
        partidoRepository.save(partido); // Si te marca error aquí, cámbialo por "partido"

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Resultado guardado en la base de datos.");
        return respuesta;
    }

    @GetMapping("/vs")
    public Map<String, Object> obtenerHistorialVs(@RequestParam String local, @RequestParam String rival) {
        String loc = local.trim().toUpperCase();
        String riv = rival.trim().toUpperCase();

        List<Partido> partidos = partidoRepository.findByEquipoAAndEquipoBOrEquipoAAndEquipoB(loc, riv, riv, loc);

        int ganadosLocal = 0;
        int perdidosLocal = 0;

        for (Partido p : partidos) {
            if (p.getGanador().equals(loc)) {
                ganadosLocal++;
            } else if (p.getGanador().equals(riv)) {
                perdidosLocal++;
            }
        }

        int totales = partidos.size();
        double probabilidadVictoria = 0.0;
        if (totales > 0) {
            probabilidadVictoria = ((double) ganadosLocal / totales) * 100;
            probabilidadVictoria = Math.round(probabilidadVictoria * 10.0) / 10.0;
        }

        Optional<Equipo> eLocal = equipoRepository.findById(loc);
        Optional<Equipo> eRival = equipoRepository.findById(riv);

        Map<String, Object> resultado = new HashMap<>();
        resultado.put("ganados", ganadosLocal);
        resultado.put("perdidos", perdidosLocal);
        resultado.put("totales", totales);
        resultado.put("probabilidad", probabilidadVictoria);
        resultado.put("fotoLocal", eLocal.isPresent() ? eLocal.get().getFoto() : "");
        resultado.put("fotoRival", eRival.isPresent() ? eRival.get().getFoto() : "");

        return resultado;
    }
}
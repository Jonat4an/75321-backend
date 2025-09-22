package com.uniminuto.primer_parcial.servicios;

import com.uniminuto.primer_parcial.modelos.Cita;
import com.uniminuto.primer_parcial.modelos.Receta;
import com.uniminuto.primer_parcial.repositorios.CitaRepository;
import com.uniminuto.primer_parcial.repositorios.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    @Autowired
    private CitaRepository citaRepository;

    public Receta guardarReceta(Receta receta, Long citaId) {
        Optional<Cita> cita = citaRepository.findById(citaId);
        if (cita.isPresent()) {
            receta.setCita(cita.get());
            return recetaRepository.save(receta);
        }
        return null; // Devuelve null si la cita no se encuentra
    }
}
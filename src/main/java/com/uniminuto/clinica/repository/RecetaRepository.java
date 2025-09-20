/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uniminuto.clinica.repository;

import com.uniminuto.clinica.entity.Receta;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Brayan Zabala
 */
public interface RecetaRepository extends JpaRepository<Receta, Long> {
    
    /**
     * Retorna los pacientes organizados por fecha de naciemiento de mayor a menor 
     * 
     * @param citaId
     * @param receta
     * @return 
     */
    List<Receta> crearReceta(Integer citaId, Receta receta);
    Optional<Receta> obtenerRecetaPorCita(Integer citaId);
    
}

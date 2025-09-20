/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uniminuto.clinica.service;

import com.uniminuto.clinica.entity.Receta;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Brayan Zabala
 */
public interface RecetaService {
    Receta save(Receta receta);
    
    List<Receta> listarTodo();
    List<Receta> crearReceta(Integer citaId, Receta receta); /** Crea una receta para una cita**/

    /**
     * Crea una receta para una cita
     * @param citaId
     * @return 
     */
    Optional<Receta> obtenerRecetaPorCita(Long citaId); 
    
}

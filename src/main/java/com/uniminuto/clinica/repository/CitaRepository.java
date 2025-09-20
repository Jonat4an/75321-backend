/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uniminuto.clinica.repository;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.model.RespuestaRs;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Brayan Zabala
 */
public interface CitaRepository  extends JpaRepository<Cita, Long> {
    
    /**
     *
     * @param cita
     * @return
     */
    Cita save(Cita cita); 

    /**
     *
     * @return el orden de la cita de la más reciente a la mas lejana.
     */
    List<Cita> findAllByOrderByFechaHoraAsc();
    
        
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uniminuto.clinica.repository;

import com.uniminuto.clinica.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Brayan Zabala
 */
public interface CitaRepository  extends JpaRepository<Cita, Long> {
    

    Cita save(Cita cita); 
    
}

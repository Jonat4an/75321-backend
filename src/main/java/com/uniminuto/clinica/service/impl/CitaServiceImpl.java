/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.clinica.service.impl;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.repository.CitaRepository;
import com.uniminuto.clinica.service.CitaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Brayan Zabala
 */
@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    //@Override
    //public Cita save(Cita cita){
    //    return citaRepository.save(cita);
    //}

    @Override
    public List<Cita> listarTodo() {
        return citaRepository.findAll();
    }

    @Override
    public List<Cita> findAllByOrderByFechaHoraAsc() {
        return citaRepository.findAllByOrderByFechaHoraAsc();
    
    }

    @Override
    public Cita save(Cita cita) {
        return citaRepository.save(cita); 
    }
}

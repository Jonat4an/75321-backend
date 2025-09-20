/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.clinica.service.impl;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.entity.Receta;
import com.uniminuto.clinica.repository.CitaRepository;
import com.uniminuto.clinica.repository.RecetaRepository;
import com.uniminuto.clinica.service.RecetaService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Brayan Zabala
 */

@Service
public class RecetaServiceImpl implements RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;
    
    @Autowired
    private CitaRepository citaRepository;
    
    @Override
    public List<Receta> listarTodo() {
        return recetaRepository.findAll();
    }

    @Override
    public Receta save(Receta receta) {
        return recetaRepository.save(receta);
    }

    /**
     *
     * @param citaId
     * @param receta
     * @return
     */
    public Receta crearReceta(Integer citaId, Receta receta) {
        return recetaRepository.crearReceta(receta);
    }

    @Override
    public Optional<Receta> obtenerRecetaPorCita(Long citaId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
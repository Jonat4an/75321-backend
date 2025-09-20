/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.uniminuto.clinica.api;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.model.RespuestaRs;
import java.util.List;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 *
 * @author Brayan Zabala
 */
@CrossOrigin(origins = "*")
@RequestMapping("/cita")
public interface CitaApi {
    

    @RequestMapping(value = "/crearCita", 
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<Cita> crearCita(@RequestBody Integer pacienteId,
            @RequestBody Integer medicoId,@RequestBody Cita cita) throws BadRequestException;
    
    @RequestMapping(value = "/guardarCitaId", 
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<RespuestaRs> guardarCitaId(@RequestBody Cita cita) throws BadRequestException;
    
    @RequestMapping(value = "/listar",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Cita>> listarCitas();
    
    /**@RequestMapping(value = "/ordenar",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Cita>> findAllByOrderByFechaHoraDesc();**/
    
/**    @RequestMapping(value = "/buscar-por-lol",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Paciente>> obtenerPacientePorGeneroTipDoc(
            @RequestParam String genero,@RequestParam String tipoDoc
    ) throws BadRequestException;**/
}

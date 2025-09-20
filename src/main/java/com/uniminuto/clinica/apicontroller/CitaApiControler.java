/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.CitaApi;
import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.entity.Medico;
import com.uniminuto.clinica.entity.Paciente;
import com.uniminuto.clinica.model.RespuestaRs;
import com.uniminuto.clinica.service.CitaService;
import com.uniminuto.clinica.service.MedicoService;
import com.uniminuto.clinica.service.PacienteService;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Brayan Zabala
 */
@RestController
public class CitaApiControler implements CitaApi {

    @Autowired
    private PacienteService pacienteService;
    
    @Autowired
    private MedicoService medicoService;
    
    @Autowired
    private CitaService citaService;

    
    @Override
    public ResponseEntity<RespuestaRs> guardarCitaId(Cita cita) throws BadRequestException{
        List<Paciente> pacientes;
        List<Medico> medicos;
        RespuestaRs respuesta = new RespuestaRs();
        try {
            pacientes = pacienteService.obtenerPacientePorDocumento(cita.getPaciente().getNumeroDocmento());
            medicos = medicoService.obtenerMedicoPorDocumento(cita.getMedico().getNumeroDocumento());
            cita.setPaciente(pacientes.getFirst());
            cita.setMedico(medicos.getFirst());
                this.citaService.save(cita);
            respuesta.setMensaje("Cita Creada Correctamente");
            respuesta.setStatus(200);
        }catch (Exception ex) {
            respuesta.setMensaje("La cita no pudo ser creada");
            respuesta.setStatus(500);
        }
        return ResponseEntity.ok(respuesta);
    }
    
    @Override
    public ResponseEntity<Cita> crearCita(Integer pacienteId, Integer medicoId, Cita cita) throws BadRequestException{
        Paciente paciente = (Paciente) pacienteService.obtenerPacientePorDocumento(pacienteId.toString());
        Medico medico = (Medico) medicoService.obtenerMedicoPorDocumento(medicoId.toString());
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        //return ResponseEntity.ok(this.citaService.save(cita));
        return null;
    }

    /*@Override
    public ResponseEntity<Cita> crearCita(Integer pacienteId, Integer medicoId, Cita cita) throws BadRequestException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }*/

    @Override
    public ResponseEntity<List<Cita>> listarCitas() {
        return ResponseEntity.ok(this.citaService.listarTodo());
    }

    /**@Override
    public ResponseEntity<List<Cita>> findAllByOrderByFechaHoraDesc() {
        return ResponseEntity.ok(this.citaService.findAllByOrderByFechaHoraDesc());**/
    
}

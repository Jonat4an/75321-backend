package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.ClinicaApi;
import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.entity.Medico;
import com.uniminuto.clinica.entity.Paciente;
import com.uniminuto.clinica.model.RespuestaRs;
import com.uniminuto.clinica.service.CitaService;
import com.uniminuto.clinica.service.ClinicaService;
import com.uniminuto.clinica.service.MedicoService;
import com.uniminuto.clinica.service.PacienteService;
import java.util.List;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author lmora
 */
@RestController
public class ClinicaApiController implements ClinicaApi {
    @Autowired
    private ClinicaService clinicaService;
    
    @Autowired
    private CitaService citaService;
    
    @Autowired
    private PacienteService pacienteService;
    
    @Autowired
    private MedicoService medicoService;
    
    @Override
    public ResponseEntity<RespuestaRs> testService() {       
        return ResponseEntity.ok(this.clinicaService.test());
    }

    @Override
    public ResponseEntity<List<Cita>> listarCitas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public ResponseEntity<Cita> crearCita(Integer pacienteId, Integer medicoId, Cita cita) throws BadRequestException{
        List<Paciente> pacientes = pacienteService.obtenerPacientePorDocumento(pacienteId.toString());
        List<Medico> medicos = medicoService.obtenerMedicoPorDocumento(medicoId.toString());
        cita.setPaciente(pacientes.getFirst());
        cita.setMedico(medicos.getFirst());
        //return ResponseEntity.ok(this.citaService.save(cita));
        return null;
    }

    @Override
    public ResponseEntity<List<Cita>> findAllByOrderByFechaHoraAsc() {
        return ResponseEntity.ok(this.citaService.findAllByOrderByFechaHoraAsc());
    }
}

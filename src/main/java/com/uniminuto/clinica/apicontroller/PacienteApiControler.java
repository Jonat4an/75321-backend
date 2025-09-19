package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.PacienteApi;
import com.uniminuto.clinica.entity.Paciente;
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
public class PacienteApiControler implements PacienteApi {
    @Autowired
    private PacienteService pacienteService;

    @Override
    public ResponseEntity<List<Paciente>> listarPaciente() {
        return ResponseEntity.ok(this.pacienteService.listarTodo());
    }
    
    @Override
    public ResponseEntity<List<Paciente>> 
        obtenerPacientePorDocumento(String numeroDocumento) 
                throws BadRequestException{
       return ResponseEntity.ok(this.pacienteService
               .obtenerPacientePorDocumento(numeroDocumento));
    }

    @Override
    public ResponseEntity<List<Paciente>> findAllByOrderByFechaNacimientoAsc() {
        return ResponseEntity.ok(this.pacienteService.findAllByOrderByFechaNacimientoAsc());
    }

    @Override
    public ResponseEntity<List<Paciente>> obtenerPacientePorGeneroTipDoc(String genero, String tipoDoc) throws BadRequestException {
        return ResponseEntity.ok(this.pacienteService.obtenerPacientePorGeneroTipDoc(genero, tipoDoc));
    }




}

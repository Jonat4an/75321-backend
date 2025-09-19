package com.uniminuto.clinica.service;

import com.uniminuto.clinica.entity.Paciente;
import java.util.List;
import org.apache.coyote.BadRequestException;

/**
 *
 * @author lmora
 */
public interface PacienteService {
     List<Paciente> listarTodo();
     
     List<Paciente> findAllByOrderByFechaNacimientoAsc();  // más viejos a más jóvenes
     List<Paciente> findAllByOrderByFechaNacimientoDesc();// más jóvenes a más viejos
     List<Paciente> obtenerPacientePorDocumento(String numeroDocumento) throws BadRequestException;
     List<Paciente> obtenerPacientePorGeneroTipDoc(String genero, String tipoDoc) throws BadRequestException;
}

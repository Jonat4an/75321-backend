package com.uniminuto.clinica.api;

import com.uniminuto.clinica.entity.Paciente;
import java.util.List;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author lmora
 */
@CrossOrigin(origins = "*")
@RequestMapping("/paciente")
public interface PacienteApi {

    @RequestMapping(value = "/listar",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Paciente>> listarPaciente();

    /**
     *
     * @param numeroDocumento
     * @return
     * @throws BadRequestException
     */
    @RequestMapping(value = "/buscar-por-documento",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Paciente>> obtenerPacientePorDocumento(
            @RequestParam String numeroDocumento
    ) throws BadRequestException;
    
    @RequestMapping(value="/ordenados",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Paciente>> findAllByOrderByFechaNacimientoAsc();
    
    @RequestMapping(value = "/buscar-por-generoTipo ",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<Paciente>> obtenerPacientePorGeneroTipDoc(
            @RequestParam String genero,@RequestParam String tipoDoc
    ) throws BadRequestException;
 /**   public List<Paciente> listarPacientesOrdenados() {
        return pacienteRepository.findAllByOrderByFechaNacimientoAsc();
    }**/

}

package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.MedicoApi;
import com.uniminuto.clinica.entity.Medico;
import com.uniminuto.clinica.service.MedicoService;
import java.util.List;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para gestión de médicos.
 *
 * @author lmora
 */
@RestController
public class MedicoApiController implements MedicoApi {

    /**
     * Servicio para operaciones de médicos.
     */
    @Autowired
    private MedicoService medicoService;

    /**
     * Lista todos los médicos registrados.
     *
     * @return lista de médicos
     */
    @Override
    public ResponseEntity<List<Medico>> listarMedicos() {
        return ResponseEntity.ok(this.medicoService.listarTodo());
    }

    /**
     * Lista médicos por especialidad.
     *
     * @param codigoEspecializacion código de especialidad
     * @return lista de médicos
     * @throws BadRequestException si código inválido
     */
    @Override
    public ResponseEntity<List<Medico>>
    listarPorEspecialidad(String codigoEspecializacion)
            throws BadRequestException{
        return ResponseEntity.ok(this.medicoService
                .obtenerMedicosPorEspecializacion(codigoEspecializacion));
    }
}
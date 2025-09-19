package com.uniminuto.clinica.service.impl;

import com.uniminuto.clinica.entity.Paciente;
import com.uniminuto.clinica.repository.PacienteRepository;
import com.uniminuto.clinica.service.PacienteService;
import java.util.List;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author lmora
 */
@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public List<Paciente> listarTodo() {
        return pacienteRepository.findAll();
    }
    

    @Override
    public List<Paciente> obtenerPacientePorDocumento(String numeroDocumento) throws BadRequestException {
        return pacienteRepository.obtenerPacientePorDocumento(numeroDocumento);
    }
    
    @Override
    public List<Paciente> findAllByOrderByFechaNacimientoAsc() {
        return pacienteRepository.findAllByOrderByFechaNacimientoAsc();
    }

    @Override
    public List<Paciente> findAllByOrderByFechaNacimientoDesc() {
        return pacienteRepository.findAllByOrderByFechaNacimientoDesc();
    }

    @Override
    public List<Paciente> obtenerPacientePorGeneroTipDoc(String generoX, String tipoDocX) throws BadRequestException {
        return pacienteRepository.obtenerPacientePorGeneroTipDoc(generoX, tipoDocX);
    }

}

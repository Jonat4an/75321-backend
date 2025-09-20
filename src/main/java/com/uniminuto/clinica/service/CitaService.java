package com.uniminuto.clinica.service;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.model.RespuestaRs;
import java.util.List;

/**
 *
 * @author lmora
 */
public interface CitaService {
    Cita save(Cita cita); 
    
    //Cita save(Cita cita); 
    List<Cita> listarTodo();
    
    List<Cita> findAllByOrderByFechaHoraAsc();// Cita más reciente a la más lejana.
}

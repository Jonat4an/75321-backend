package com.uniminuto.clinica.repository;

import com.github.houbb.heaven.annotation.reflect.Param;
import com.uniminuto.clinica.entity.Paciente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author lmora
 */
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    
    /**
     * Retorna los pacientes organizados por fecha de naciemiento de mayor a menor 
     * 
     * @return 
     */
    List<Paciente> findAllByOrderByFechaNacimientoAsc();  
    
    /**
     * Retorna los pacientes organizados por fecha de naciemiento de menos a mayor
     * 
     * @return 
     */
    List<Paciente> findAllByOrderByFechaNacimientoDesc(); // más jóvenes a más viejos

    /**
     * Retorna los pacientes consultados por el número de documento
     * 
     * @param documento
     * @return 
     */
    @Query("SELECT p FROM Paciente p WHERE p.numeroDocmento = :documento")
    List<Paciente> obtenerPacientePorDocumento(@Param("documento") String documento);
    
    /**
     * Retorna los pacientes consultados por genero y tipo de documento
     * 
     * @param genero
     * @param tipoDoc
     * @return 
     */
    @Query("SELECT p FROM Paciente p WHERE p.genero = :genero and p.tipoDocumento = :tipoDoc")
    List<Paciente> obtenerPacientePorGeneroTipDoc(@Param("genero") String genero,@Param("tipoDoc") String tipoDoc);
}

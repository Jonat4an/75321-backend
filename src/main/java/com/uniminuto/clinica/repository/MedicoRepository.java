package com.uniminuto.clinica.repository;

import com.github.houbb.heaven.annotation.reflect.Param;
import com.uniminuto.clinica.entity.Especializacion;
import com.uniminuto.clinica.entity.Medico;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author lmora
 */
@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
    
    List<Medico> findByEspecializacion(Especializacion e);
    
    Optional<Medico> findByRegistroProfesional(String registro);
    
    /**
     * Retorna los pacientes consultados por el número de documento
     * 
     * @param documento
     * @return 
     */
    @Query("SELECT m FROM Medico m WHERE m.numeroDocumento = :documento")
    List<Medico> obtenerMedicoPorDocumento(@Param("documento") String documento);
    
    //POST http://localhost:8080/citas/crear/200000006/1001001004
    
}

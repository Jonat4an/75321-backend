package com.uniminuto.primer_parcial.repositorios;

import com.uniminuto.primer_parcial.modelos.Medico; // Esta importación es fundamental
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
}
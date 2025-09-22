package com.uniminuto.primer_parcial.repositorios;

import com.uniminuto.primer_parcial.modelos.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, Long> {
}
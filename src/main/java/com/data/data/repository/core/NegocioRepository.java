package com.data.data.repository.core;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.data.data.model.module.bodega.Negocios;

public interface NegocioRepository extends JpaRepository<Negocios, Integer> {

    /**
     * Busca y devuelve una lista de Negocios por el ID de la Empresa (idEmpresa).
     * Spring Data JPA genera la consulta automáticamente.
     * El campo en la entidad es 'idEmpresa'.
     */
    List<Negocios> findByIdEmpresa(Integer idEmpresa);

}

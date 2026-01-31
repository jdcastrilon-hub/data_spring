package com.data.data.repository.core;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.data.model.core.Sucursales;

public interface SucursalesRepository extends  JpaRepository<Sucursales,Integer>{

    /**
     * Busca y devuelve una lista de Negocios por el ID de la Empresa (idEmpresa).
     * Spring Data JPA genera la consulta automáticamente.
     * El campo en la entidad es 'idEmpresa'.
     */
    List<Sucursales> findByIdEmpresa(Integer idEmpresa);

}

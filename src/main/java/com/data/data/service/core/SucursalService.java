package com.data.data.service.core;

import java.util.List;
import java.util.Optional;

import com.data.data.model.core.Sucursales;
import com.data.data.pojos.bodega.SucursalxBodegas;

public interface SucursalService {
    // Lista Completa
    List<Sucursales> findAll();

    // Guardar y editar registros
    Sucursales save(Sucursales objecto);

    // Buscar Categoria por llaves
    Optional<Sucursales> findByID(String Codemp);

    // Elimninar Categoria
    void deleteById(Integer idEmp);

    // Lista Sucursales x Empresa
    List<Sucursales> findByidEmpresa(Integer idEmpresa);

    //Lista Sucursales x Bodega
    List<SucursalxBodegas> findByBodegas();
}

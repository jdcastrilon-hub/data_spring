package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.bodega.Unidades;

public interface UnidadesService {
    // Lista Completa
    List<Unidades> findAll();

    // Guardar y editar
    Unidades save(Unidades objecto);

    //Eliminar
    void deleteById(Integer IdUnidad);

    // Buscar Categoria por llaves
    Optional<Unidades> findById(Integer IdUnidad);

}

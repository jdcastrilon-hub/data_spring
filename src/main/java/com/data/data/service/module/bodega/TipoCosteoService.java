package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;
import com.data.data.model.module.bodega.TipoCosteo;

public interface TipoCosteoService {
    // Lista Completa
    List<TipoCosteo> findAll();

    // Guardar y editar
    TipoCosteo save(TipoCosteo objecto);

    // Eliminar
    void deleteById(Integer IdUnidad);

    // Buscar Categoria por llaves
    Optional<TipoCosteo> findById(Integer IdUnidad);
}

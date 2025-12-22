package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.bodega.Lotes;

public interface LoteService {
    // Lista Completa
    List<Lotes> findAll();

    // Guardar y editar
    Lotes save(Lotes objecto);

    // Eliminar por llaves
    void deleteById(Integer id);

    // Buscar por llaves
    Optional<Lotes> findById(Integer id);

}

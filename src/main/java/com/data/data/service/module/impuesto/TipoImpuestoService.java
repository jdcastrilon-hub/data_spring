package com.data.data.service.module.impuesto;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.impuesto.TipoImpuesto;

public interface TipoImpuestoService {
    // Lista Completa
    List<TipoImpuesto> findAll();

    // Guardar y editar
    TipoImpuesto save(TipoImpuesto objecto);

    // Eliminar
    void deleteById(Integer Id);

    // Buscar Categoria por llaves
    Optional<TipoImpuesto> findById(Integer Id);
}

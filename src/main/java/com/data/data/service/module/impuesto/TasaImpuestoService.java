package com.data.data.service.module.impuesto;

import java.util.List;
import java.util.Optional;

import com.data.data.interfaces.impuestos.ImpuestoCombo;
import com.data.data.model.module.impuesto.TasaImpuesto;

public interface TasaImpuestoService {
    // Lista Completa
    List<TasaImpuesto> findAll();

    // Guardar y editar
    TasaImpuesto save(TasaImpuesto objecto);

    // Eliminar
    void deleteById(Integer Id);

    // Buscar Categoria por llaves
    Optional<TasaImpuesto> findById(Integer Id);

    //Tasa Impuestos
    List<ImpuestoCombo> findImpuestos();
    
}

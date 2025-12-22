package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import com.data.data.interfaces.module.bodega.AjusteStockListArticulos;
import com.data.data.model.module.bodega.AjusteStock;
import com.data.data.pojos.bodega.AjusteStockListView;

public interface AjusteStockService {
    // Lista Completa
    List<AjusteStock> findAll();

    // Lista DTO para paginacion
    List<AjusteStockListView> listaPaginacion();

    // Guardar y editar
    AjusteStock save(AjusteStock objecto);

    // Eliminar
    void deleteById(Integer Id_trans);

    // Buscar Ajuste por llaves
    Optional<AjusteStock> findById(Integer Id_trans);

    // Buscar Articulos de un ajuste de stock
    List<AjusteStockListArticulos> findArticulosById(Integer Id_trans);
}

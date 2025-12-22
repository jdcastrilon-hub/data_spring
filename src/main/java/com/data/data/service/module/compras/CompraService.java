package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;
import com.data.data.model.module.compras.Compra;

public interface CompraService {
 // Lista Completa
    List<Compra> findAll();

    // Lista DTO para paginacion
    //List<AjusteStockListView> listaPaginacion();

    // Guardar y editar
    Compra save(Compra objecto);

    // Eliminar
    void deleteById(Integer Id_trans);

    // Buscar Ajuste por llaves
    Optional<Compra> findById(Integer Id_trans);

    // Buscar Articulos de un ajuste de stock
    //List<AjusteStockListArticulos> findArticulosById(Integer Id_trans);
}

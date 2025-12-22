package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.data.data.interfaces.module.bodega.TrasladoBodegaListView;
import com.data.data.model.module.bodega.TrasladoBodega;

public interface TrasladoBodegaService {
    // Lista Completa
    List<TrasladoBodega> findAll();

    // Lista DTO para paginacion
    Page<TrasladoBodegaListView> listaPaginacion(Pageable pageable);

    // Guardar y editar
    TrasladoBodega save(TrasladoBodega objecto);

    // Eliminar
    void deleteById(Integer Id_trans);

    // Buscar Categoria por llaves
    Optional<TrasladoBodega> findById(Integer Id_trans);
}

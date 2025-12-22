package com.data.data.service.module.bodega;

import java.util.List;

import com.data.data.interfaces.module.bodega.EstadosListView;
import com.data.data.model.module.bodega.Estados;

public interface EstadosService {
    // Lista Completa
    List<Estados> findAll();

    // Lista para seleccion de combox
    List<EstadosListView> findAllSelection();

    // Guardar y editar
    Estados save(Estados objecto);
}

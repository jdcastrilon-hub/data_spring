package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.data.data.model.module.bodega.Bodegas;
import com.data.data.pojos.bodega.BodegaListView;
import com.data.data.pojos.bodega.BodegaPojo;
import com.data.data.pojos.bodega.StockDisponiblexBodega;

public interface BodegaService {
    // Lista Completa
    List<Bodegas> findAll();

    // Lista con paginacion Paginacion
    Page<BodegaListView> findAllPage(Pageable pageable);

    // Lista para seleccion de combox
    List<BodegaListView> findAllSelection();

    // Guardar y editar
    Bodegas save(Bodegas objecto);

    // Eliminar
    void deleteById(Integer id);

    // Buscar Categoria por llaves
    Optional<Bodegas> findById(Integer id);

    // Lista Bodegas x sucursal
    List<BodegaPojo> findBySucursal(Integer idSucursal);

    // Funciones
    List<StockDisponiblexBodega> StockDisponibleBodega(Integer idArticulo, Integer idBodega, Integer idEstado);
}

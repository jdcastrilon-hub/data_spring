package com.data.data.service.module.bodega;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.data.data.model.reports.InventarioxBodega;
import com.data.data.pojos.bodega.EmpresaxNegocioxSucursalesxBodegas;

public interface InventarioStock {

    // Lista Empresa / Negocios / Sucursales / Bodegas
    List<EmpresaxNegocioxSucursalesxBodegas> FiltroEmpresa();

    List<InventarioxBodega> getDatosInventarioxBodegas();

    // Lista con paginacion Paginacion
    Page<InventarioxBodega> getDatosInventarioxBodegasPage(Pageable pageable);

}

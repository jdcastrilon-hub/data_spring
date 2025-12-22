package com.data.data.service.module.bodega;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.data.data.model.core.Empresas;
import com.data.data.model.core.Sucursales;
import com.data.data.model.module.bodega.Negocios;
import com.data.data.model.reports.InventarioxBodega;
import com.data.data.pojos.bodega.BodegaPojo;
import com.data.data.pojos.bodega.EmpresaxNegocioxSucursalesxBodegas;
import com.data.data.pojos.bodega.SucursalxBodegas;
import com.data.data.repository.core.EmpresaRepository;
import com.data.data.repository.core.NegocioRepository;
import com.data.data.repository.core.SucursalesRepository;
import com.data.data.repository.module.bodega.BodegaRepository;

@Service
public class InventarioStockImpl implements InventarioStock {

    @Autowired
    private EmpresaRepository servicio_empresa;

    @Autowired
    private NegocioRepository servicio_negocio;

    @Autowired
    private SucursalesRepository servicio_sucursales;

    @Autowired
    private BodegaRepository servicio_bodegas;

    @Override
    public List<EmpresaxNegocioxSucursalesxBodegas> FiltroEmpresa() {
        List<EmpresaxNegocioxSucursalesxBodegas> Filtros = new ArrayList<>();
        List<Empresas> empresas = (List<Empresas>) servicio_empresa.findAll();

        for (Empresas empresa : empresas) {
            // instancia objecto principal
            EmpresaxNegocioxSucursalesxBodegas objecto = new EmpresaxNegocioxSucursalesxBodegas();

            // Consulta lista de negocios para la empresa
            List<Negocios> list_negocios = servicio_negocio.findByIdEmpresa(empresa.getId_emp());

            // Consulta lista de sucursales
            List<Sucursales> list_sucursales = (List<Sucursales>) servicio_sucursales
                    .findByIdEmpresa(empresa.getId_emp());

            List<SucursalxBodegas> Sucursales=new ArrayList<>();        

            for (Sucursales sucursal : list_sucursales) {
                SucursalxBodegas objectoSucursal = new SucursalxBodegas();
                objectoSucursal.setCodSucursal(sucursal.getCodSucursal());
                objectoSucursal.setNomSucursal(sucursal.getNomSucursal());
                // Consultar Bodegas de la sucursal
                List<BodegaPojo> listBodega= (List<BodegaPojo>) servicio_bodegas.ListBodegasXSucursal(sucursal.getId());
                //Asignar lista de bodegas a la sucursal
                objectoSucursal.setList_bodegas(listBodega);
                Sucursales.add(objectoSucursal);
            }

            // asignacion de variables
            objecto.setIdEmpresa(empresa.getId_emp());
            objecto.setNombreEmpresa(empresa.getNomEmp());
            objecto.setNegocios(list_negocios);
            objecto.setSucursales(Sucursales);

            // Añadir al arreglo principal
            Filtros.add(objecto);

        }

        return Filtros;
    }

    @Override
    public List<InventarioxBodega> getDatosInventarioxBodegas() {
        return servicio_bodegas.InventarioxBodega();
    }

    @Override
    public Page<InventarioxBodega> getDatosInventarioxBodegasPage(Pageable pageable) {
        return servicio_bodegas.InventarioxBodegaPage(pageable);
    }

}

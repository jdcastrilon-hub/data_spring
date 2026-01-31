package com.data.data.service.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.data.model.core.Sucursales;
import com.data.data.pojos.bodega.BodegaPojo;
import com.data.data.pojos.bodega.SucursalxBodegas;
import com.data.data.repository.core.SucursalesRepository;
import com.data.data.repository.module.bodega.BodegaRepository;

import jakarta.transaction.Transactional;

@Service
public class SucursalServiceImpl implements SucursalService {

    @Autowired
    private SucursalesRepository servicio;

    @Autowired
    private BodegaRepository servicio_bodegas;

    @Override
    public List<Sucursales> findAll() {
        return (List<Sucursales>) servicio.findAll();
    }

    @Override
    @Transactional
    public Sucursales save(Sucursales objecto) {
        return servicio.save(objecto);
    }

    @Override
    public Optional<Sucursales> findByID(String Codemp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByID'");
    }

    @Override
    public void deleteById(Integer idEmp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<Sucursales> findByidEmpresa(Integer idEmpresa) {
        return (List<Sucursales>) servicio.findByIdEmpresa(idEmpresa);
    }

    @Override
    public List<SucursalxBodegas> findByBodegas() {
        List<SucursalxBodegas> Filtros = new ArrayList<>();
        List<Sucursales> list_sucursales = servicio.findAll();
        for (Sucursales sucursal : list_sucursales) {
            SucursalxBodegas objecto = new SucursalxBodegas();
            objecto.setId(sucursal.getId());
            objecto.setIdEmpresa(sucursal.getIdEmpresa());
            objecto.setCodSucursal(sucursal.getCodSucursal());
            objecto.setNomSucursal(sucursal.getNomSucursal());
            // Consultar Bodegas de la sucursal
            List<BodegaPojo> listBodega = (List<BodegaPojo>) servicio_bodegas.ListBodegasXSucursal(sucursal.getId());
            objecto.setList_bodegas(listBodega);
            Filtros.add(objecto);
        }

        return Filtros;
    }

}

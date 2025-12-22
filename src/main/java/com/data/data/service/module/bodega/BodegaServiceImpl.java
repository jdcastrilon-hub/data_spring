package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.data.data.model.module.bodega.Bodegas;
import com.data.data.pojos.bodega.BodegaListView;
import com.data.data.pojos.bodega.BodegaPojo;
import com.data.data.pojos.bodega.StockDisponiblexBodega;
import com.data.data.repository.module.bodega.BodegaRepository;

import jakarta.transaction.Transactional;

@Service
public class BodegaServiceImpl implements BodegaService {

    @Autowired
    private BodegaRepository servicio;

    @Override
    public List<Bodegas> findAll() {
        return (List<Bodegas>) servicio.findAll();
    }

    @Override
    @Transactional
    public Bodegas save(Bodegas objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<Bodegas> findById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<StockDisponiblexBodega> StockDisponibleBodega(Integer idArticulo, Integer idBodega, Integer idEstado) {
        return (List<StockDisponiblexBodega>) servicio.StockDisponiblexBodegaxEstado(idArticulo, idBodega, idEstado);
    }

    @Override
    public List<BodegaPojo> findBySucursal(Integer idSucursal) {
        return (List<BodegaPojo>) servicio.ListBodegasXSucursal(idSucursal);
    }

    @Override
    public Page<BodegaListView> findAllPage(Pageable pageable) {
        return servicio.findAllPage(pageable);
    }

    @Override
    public List<BodegaListView> findAllSelection() {
        return servicio.findAllSelection();
    }

}

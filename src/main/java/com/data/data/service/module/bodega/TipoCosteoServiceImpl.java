package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.TipoCosteo;
import com.data.data.repository.module.bodega.TipoCosteoRepository;

@Service
public class TipoCosteoServiceImpl implements TipoCosteoService {

    @Autowired
    private TipoCosteoRepository servicio;

    @Override
    public List<TipoCosteo> findAll() {
        return (List<TipoCosteo>) servicio.findAll();
    }

    @Override
    @Transactional
    public TipoCosteo save(TipoCosteo objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer IdUnidad) {
        this.servicio.deleteById(IdUnidad);
    }

    @Override
    public Optional<TipoCosteo> findById(Integer IdUnidad) {
        return this.servicio.findById(IdUnidad);
    }

}

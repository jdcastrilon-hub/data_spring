package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.Unidades;
import com.data.data.repository.module.bodega.UnidadesRepository;

@Service
public class UnidadesServiceImpl implements UnidadesService {

    @Autowired
    private UnidadesRepository servicio;

    @Override
    public List<Unidades> findAll() {
        return (List<Unidades>) servicio.findAll();
    }

    @Override
    @Transactional
    public Unidades save(Unidades objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer IdUnidad) {
         this.servicio.deleteById(IdUnidad);
    }

    @Override
    public Optional<Unidades> findById(Integer IdUnidad) {
        return this.servicio.findById(IdUnidad);
    }

}

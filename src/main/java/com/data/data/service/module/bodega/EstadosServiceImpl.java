package com.data.data.service.module.bodega;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.interfaces.module.bodega.EstadosListView;
import com.data.data.model.module.bodega.Estados;
import com.data.data.repository.module.bodega.EstadoRepository;

@Service
public class EstadosServiceImpl implements EstadosService {

    @Autowired
    private EstadoRepository servicio;

    @Override
    public List<Estados> findAll() {
        return (List<Estados>) servicio.findAll();
    }

    @Override
    @Transactional
    public Estados save(Estados objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public List<EstadosListView> findAllSelection() {
        return this.servicio.findAllSelection();
    }

}

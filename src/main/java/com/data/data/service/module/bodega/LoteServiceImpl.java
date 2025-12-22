package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.Lotes;
import com.data.data.repository.module.bodega.LoteRespository;

@Service
public class LoteServiceImpl implements LoteService {

    @Autowired
    private LoteRespository servicio;

    @Override
    public List<Lotes> findAll() {
        return (List<Lotes>) servicio.findAll();
    }

    @Override
    @Transactional
    public Lotes save(Lotes objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<Lotes> findById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}

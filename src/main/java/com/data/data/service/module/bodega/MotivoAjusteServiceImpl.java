package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.model.module.bodega.MotivoAjusteStock;
import com.data.data.pojos.bodega.MotivosAjusteView;
import com.data.data.pojos.bodega.NegocioXCategorias;
import com.data.data.repository.module.bodega.MotivoAjusteRepository;

@Service
public class MotivoAjusteServiceImpl implements MotivoAjusteService {

    @Autowired
    private MotivoAjusteRepository servicio;

    @Override
    public List<MotivoAjusteStock> findAll() {
        return (List<MotivoAjusteStock>) servicio.findAll();
    }

    @Override
    @Transactional
    public MotivoAjusteStock save(MotivoAjusteStock objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<MotivoAjusteStock> findById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<NegocioXCategorias> negocioxCategorias() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'negocioxCategorias'");
    }

    @Override
    public Page<MotivosAjusteView> findAllPage(Pageable pageable) {
        return (Page<MotivosAjusteView>) servicio.findAllPage(pageable);
    }

}

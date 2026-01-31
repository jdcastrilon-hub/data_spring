package com.data.data.service.module.impuesto;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.data.interfaces.impuestos.ImpuestoCombo;
import com.data.data.model.module.impuesto.TasaImpuesto;
import com.data.data.repository.module.bodega.TasaImpuestoRepository;

@Service
public class TasaImpuestoServiceImpl implements TasaImpuestoService {

    @Autowired
    private TasaImpuestoRepository servicio;

    @Override
    public List<TasaImpuesto> findAll() {
        return (List<TasaImpuesto>) servicio.findAll();
    }

    @Override
    @Transactional
    public TasaImpuesto save(TasaImpuesto objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer Id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<TasaImpuesto> findById(Integer Id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<ImpuestoCombo> findImpuestos() {
        return (List<ImpuestoCombo>) servicio.findImpuestos();
    }

}

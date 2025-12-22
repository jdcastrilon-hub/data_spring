package com.data.data.service.module.impuesto;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.data.data.model.module.impuesto.TipoImpuesto;
import com.data.data.repository.module.bodega.TipoImpustoRepository;

@Service
public class TipoImpuestoServiceImpl implements TipoImpuestoService {

    @Autowired
    private TipoImpustoRepository servicio;

    @Override
    public List<TipoImpuesto> findAll() {
        return (List<TipoImpuesto>) servicio.findAll();
    }

    @Override
    @Transactional
    public TipoImpuesto save(TipoImpuesto objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer Id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Optional<TipoImpuesto> findById(Integer Id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}

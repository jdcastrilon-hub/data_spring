package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.data.model.module.compras.TipoDocumento;
import com.data.data.repository.module.compras.TipoDocumentoRepository;

@Service
public class TipoDocumentoServiImpl implements TipoDocumentoService {

    @Autowired
    private TipoDocumentoRepository servicio;

    @Override
    public List<TipoDocumento> findAll() {
        return (List<TipoDocumento>) servicio.findAll();
    }

    @Override
    public Optional<TipoDocumento> findById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public TipoDocumento save(TipoDocumento tipoDocumento) {
        return this.servicio.save(tipoDocumento);
    }

    @Override
    public void deleteById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

}

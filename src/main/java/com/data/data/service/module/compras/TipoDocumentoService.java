package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.compras.TipoDocumento;

public interface TipoDocumentoService {
    List<TipoDocumento> findAll();

    Optional<TipoDocumento> findById(Integer id);

    TipoDocumento save(TipoDocumento tipoDocumento);

    void deleteById(Integer id);
}
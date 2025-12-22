package com.data.data.repository.module.compras;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.data.model.module.compras.TipoDocumento;

@Repository
public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Integer> {
    // Métodos personalizados si son necesarios, ej:
    // TipoDocumento findByCodigoTipoDocumento(String codigo);
}
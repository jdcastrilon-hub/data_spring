package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.compras.Persona;

public interface PersonaService {
    List<Persona> findAll();

    Optional<Persona> findById(Integer id);

    Persona save(Persona tipoDocumento);

    void deleteById(Integer id);

    
}

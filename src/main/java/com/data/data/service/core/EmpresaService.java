package com.data.data.service.core;

import java.util.List;
import java.util.Optional;

import com.data.data.model.core.Empresas;
import com.data.data.model.core.Numerador;

public interface EmpresaService {

    // Lista Completa
    List<Empresas> findAll();

    // Guardar y editar registros
    Empresas save(Empresas objecto);

    // Buscar Categoria por llaves
    Optional<Empresas> findByID(String Codemp);

    // Elimninar Categoria
    void deleteById(Integer idEmp);

    //Numerador Siguiente
    Numerador numeradorNext(String numerador); 

    //Numerador Siguiente Real
    Numerador NumeradorNextReal(String numerador); 

}

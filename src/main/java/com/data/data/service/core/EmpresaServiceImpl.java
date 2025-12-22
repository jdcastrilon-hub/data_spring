package com.data.data.service.core;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.data.model.core.Empresas;
import com.data.data.model.core.Numerador;
import com.data.data.repository.core.EmpresaRepository;

import jakarta.transaction.Transactional;

@Service
public class EmpresaServiceImpl implements EmpresaService {

    @Autowired
    private EmpresaRepository empresa;

    @Override
    public List<Empresas> findAll() {
        return (List<Empresas>) empresa.findAll();
    }

    @Override
    @Transactional
    public Empresas save(Empresas objecto) {
        return empresa.save(objecto);
    }

    @Override
    public Optional<Empresas> findByID(String Codemp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByID'");
    }

    @Override
    public void deleteById(Integer Codemp) {
        empresa.deleteById(Codemp);
    }

    @Override
    public Numerador numeradorNext(String numerador) {
       return empresa.NumeradorNext(numerador);
    }

    @Override
    public Numerador NumeradorNextReal(String numerador) {
         return empresa.NumeradorNextReal(numerador);
    }

}

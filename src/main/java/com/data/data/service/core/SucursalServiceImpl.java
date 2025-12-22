package com.data.data.service.core;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.data.model.core.Sucursales;
import com.data.data.repository.core.SucursalesRepository;

import jakarta.transaction.Transactional;

@Service
public class SucursalServiceImpl implements SucursalService {

    @Autowired
    private SucursalesRepository servicio;

    @Override
    public List<Sucursales> findAll() {
        return (List<Sucursales>) servicio.findAll();
    }

    @Override
    @Transactional
    public Sucursales save(Sucursales objecto) {
        return servicio.save(objecto);
    }

    @Override
    public Optional<Sucursales> findByID(String Codemp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByID'");
    }

    @Override
    public void deleteById(Integer idEmp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<Sucursales> findByidEmpresa(Integer idEmpresa) {
        return (List<Sucursales>) servicio.findByIdEmpresa(idEmpresa);
    }

}

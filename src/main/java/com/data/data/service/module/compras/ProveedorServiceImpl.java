package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.data.data.interfaces.module.compras.CiudadesListView;
import com.data.data.interfaces.module.compras.PersonaSearch;
import com.data.data.interfaces.module.compras.ProveedorSearch;
import com.data.data.model.module.compras.Proveedor;
import com.data.data.repository.module.compras.PersonaRepository;
import com.data.data.repository.module.compras.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    @Autowired
    private ProveedorRepository servicio;

    @Autowired
    private PersonaRepository servicioPersona;

    @Override
    public List<Proveedor> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Optional<Proveedor> findById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public Proveedor save(Proveedor objecto) {
        return this.servicio.save(objecto);
    }

    @Override
    public void deleteById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<CiudadesListView> listCiudades() {
        return servicio.ListCiudades();
    }

    @Override
    public List<PersonaSearch> findPersonaByQuery(String Query) {
        return (List<PersonaSearch>) servicioPersona.findPersonaByQuery(Query);
    }

    @Override
    public List<ProveedorSearch> findProveedorByQuery(String Query) {
        return (List<ProveedorSearch>) servicio.findProveedorByQuery(Query);
    }

}

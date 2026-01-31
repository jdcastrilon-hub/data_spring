package com.data.data.service.module.compras;

import java.util.List;
import java.util.Optional;

import com.data.data.interfaces.module.compras.CiudadesListView;
import com.data.data.interfaces.module.compras.PersonaSearch;
import com.data.data.interfaces.module.compras.ProveedorSearch;
import com.data.data.model.module.compras.Proveedor;

public interface ProveedorService {
    List<Proveedor> findAll();

    Optional<Proveedor> findById(Integer id);

    Proveedor save(Proveedor objecto);

    void deleteById(Integer id);

    List<CiudadesListView> listCiudades();

    List<PersonaSearch> findPersonaByQuery(String Query);

    List<ProveedorSearch> findProveedorByQuery(String Query);
}

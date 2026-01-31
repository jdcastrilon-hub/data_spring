package com.data.data.controller.compras;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.interfaces.module.compras.CiudadesListView;
import com.data.data.interfaces.module.compras.PersonaSearch;
import com.data.data.interfaces.module.compras.ProveedorSearch;
import com.data.data.model.module.compras.Proveedor;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.compras.ProveedorService;

@RestController
@RequestMapping("/api/compras/proveedor/")
@CrossOrigin(origins = "http://localhost:4200")
public class ProveedorController {

    @Autowired
    private ProveedorService servicio;

    @PostMapping("save")
    public ResponseEntity<ApiResponse<Proveedor>> saveCliente(@RequestBody Proveedor entity) {
        Proveedor objecto = servicio.save(entity);
        ApiResponse<Proveedor> response = new ApiResponse<>("ok", "Proveedor Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("Ciudades")
    public List<CiudadesListView> listCiudades() {
        return servicio.listCiudades();
    }

    // Buscar articulo para seleccion de filtro
    @GetMapping("PersonaSearch")
    public List<PersonaSearch> BuscarPersona(String query) {
        return servicio.findPersonaByQuery(query);
    }

    @GetMapping("ProveedorSearch")
    public List<ProveedorSearch> BuscarProveedor(String query) {
        return servicio.findProveedorByQuery(query);
    }

}

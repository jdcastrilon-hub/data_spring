package com.data.data.controller.module.bodega;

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

import com.data.data.interfaces.module.bodega.EstadosListView;
import com.data.data.model.module.bodega.Estados;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.EstadosService;

@RestController
@RequestMapping("/api/bodega/estados")
@CrossOrigin(origins = "http://localhost:4200")
public class EstadosController {

    @Autowired
    private EstadosService servicio;

    // Guardar Categoria
    @PostMapping("save")
    public ResponseEntity<ApiResponse<Estados>> saveCliente(@RequestBody Estados entity) {
        Estados objecto = servicio.save(entity);
        ApiResponse<Estados> response = new ApiResponse<>("ok", "Estado Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<Estados> ListCategorias() {
        return servicio.findAll();
    }

    @GetMapping("selection")
    public List<EstadosListView> listSelection() {
        return servicio.findAllSelection();
    }
}

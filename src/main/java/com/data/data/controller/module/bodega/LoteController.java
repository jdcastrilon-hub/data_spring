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

import com.data.data.model.module.bodega.Lotes;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.LoteService;

@RestController
@RequestMapping("/api/bodega/lote")
@CrossOrigin(origins = "http://localhost:4200")
public class LoteController {

    // Instanciamos el servicio de la categoria
    @Autowired
    private LoteService servicio;

    @PostMapping("save")
    public ResponseEntity<ApiResponse<Lotes>> saveCliente(@RequestBody Lotes entity) {
        Lotes objecto = servicio.save(entity);
        ApiResponse<Lotes> response = new ApiResponse<>("ok", "Lote Creado Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @GetMapping("list")
    public List<Lotes> ListCategorias() {
        return servicio.findAll();
    }

}

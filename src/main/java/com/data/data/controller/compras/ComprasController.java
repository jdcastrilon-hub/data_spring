package com.data.data.controller.compras;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.model.module.compras.Compra;
import com.data.data.model.module.compras.Persona;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.compras.CompraService;

@RestController
@RequestMapping("/api/compras/ocompra/")
@CrossOrigin(origins = "http://localhost:4200")
public class ComprasController {

    @Autowired
    private CompraService servicio;

    @PostMapping("save")
    public ResponseEntity<ApiResponse<Compra>> saveCliente(@RequestBody Compra entity) {
        Compra objecto = servicio.save(entity);
        ApiResponse<Compra> response = new ApiResponse<>("ok", "Compra Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}

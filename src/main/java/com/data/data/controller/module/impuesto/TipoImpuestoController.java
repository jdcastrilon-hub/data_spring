package com.data.data.controller.module.impuesto;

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

import com.data.data.model.module.impuesto.TipoImpuesto;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.impuesto.TipoImpuestoService;

@RestController
@RequestMapping("/api/impuesto/tipos")
@CrossOrigin(origins = "http://localhost:4200")
public class TipoImpuestoController {

    @Autowired
    private TipoImpuestoService servicio;

    // Guardar
    @PostMapping("save")
    public ResponseEntity<ApiResponse<TipoImpuesto>> save(@RequestBody TipoImpuesto entity) {
        TipoImpuesto objecto = servicio.save(entity);
        ApiResponse<TipoImpuesto> response = new ApiResponse<>("ok", "Tipo Impuesto Creado Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<TipoImpuesto> list() {
        return servicio.findAll();
    }

}

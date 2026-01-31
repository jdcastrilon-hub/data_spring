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

import com.data.data.interfaces.impuestos.ImpuestoCombo;
import com.data.data.model.module.impuesto.TasaImpuesto;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.impuesto.TasaImpuestoService;

@RestController
@RequestMapping("/api/impuesto/tasas")
@CrossOrigin(origins = "http://localhost:4200")
public class TasaImpuestoController {

    @Autowired
    private TasaImpuestoService servicio;

    // Guardar
    @PostMapping("save")
    public ResponseEntity<ApiResponse<TasaImpuesto>> save(@RequestBody TasaImpuesto entity) {
        TasaImpuesto objecto = servicio.save(entity);
        ApiResponse<TasaImpuesto> response = new ApiResponse<>("ok", "Tasa Impuesto Creado Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<TasaImpuesto> list() {
        return servicio.findAll();
    }

    @GetMapping("listImpuestos")
    public List<ImpuestoCombo> listImpuestos() {
        return servicio.findImpuestos();
    }
}

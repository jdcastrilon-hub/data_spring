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
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.TipoCosteoService;
import com.data.data.model.module.bodega.TipoCosteo;

@RestController
@RequestMapping("/api/bodega/tipocosteo")
@CrossOrigin(origins = "http://localhost:4200")
public class TipoCosteoController {

    @Autowired
    private TipoCosteoService servicio;

    // Guardar
    @PostMapping("save")
    public ResponseEntity<ApiResponse<TipoCosteo>> save(@RequestBody TipoCosteo entity) {
        TipoCosteo objecto = servicio.save(entity);
        ApiResponse<TipoCosteo> response = new ApiResponse<>("ok", "TipoCosteo Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<TipoCosteo> list() {
        return servicio.findAll();
    }

}

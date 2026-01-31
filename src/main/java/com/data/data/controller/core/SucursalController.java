package com.data.data.controller.core;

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

import com.data.data.model.core.Sucursales;
import com.data.data.pojos.bodega.SucursalxBodegas;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.core.SucursalService;

@RestController
@RequestMapping("/api/core/sucursal")
@CrossOrigin(origins = "http://localhost:4200")
public class SucursalController {

    @Autowired
    private SucursalService servicio;

    // Guardar
    @PostMapping("save")
    public ResponseEntity<ApiResponse<Sucursales>> save(@RequestBody Sucursales entity) {
        Sucursales objecto = servicio.save(entity);
        ApiResponse<Sucursales> response = new ApiResponse<>("ok", "Sucursal Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<Sucursales> list() {
        return servicio.findAll();
    }

    @GetMapping("sucursalesxBodega")
    public List<SucursalxBodegas> listxBodegas() {
        return servicio.findByBodegas();
    }

}

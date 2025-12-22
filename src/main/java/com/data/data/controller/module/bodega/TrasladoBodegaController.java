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

import com.data.data.model.module.bodega.TrasladoBodega;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.TrasladoBodegaService;

@RestController
@RequestMapping("/api/bodega/trasladobodega/")
@CrossOrigin(origins = "http://localhost:4200")
public class TrasladoBodegaController {

    @Autowired
    private TrasladoBodegaService servicio;

    @GetMapping("list")
    public List<TrasladoBodega> listAjustes() {
        return servicio.findAll();
    }

    @PostMapping("save")
    public ResponseEntity<ApiResponse<TrasladoBodega>> saveCliente(@RequestBody TrasladoBodega entity) {
        TrasladoBodega objecto = servicio.save(entity);
        ApiResponse<TrasladoBodega> response = new ApiResponse<>("ok", "Categoria Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

}

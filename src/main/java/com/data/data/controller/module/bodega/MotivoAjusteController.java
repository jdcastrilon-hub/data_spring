package com.data.data.controller.module.bodega;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.model.module.bodega.MotivoAjusteStock;
import com.data.data.pojos.bodega.MotivosAjusteView;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.MotivoAjusteService;

@RestController
@RequestMapping("/api/bodega/motivos")
@CrossOrigin(origins = "http://localhost:4200")
public class MotivoAjusteController {

    @Autowired
    private MotivoAjusteService servicio;

    // Guardar Motivo ajuste
    @PostMapping("save")
    public ResponseEntity<ApiResponse<MotivoAjusteStock>> saveCliente(@RequestBody MotivoAjusteStock entity) {
        MotivoAjusteStock objecto = servicio.save(entity);
        ApiResponse<MotivoAjusteStock> response = new ApiResponse<>("ok", "Categoria Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    // Lista de motivos
    @GetMapping("list")
    public List<MotivoAjusteStock> listMotivos() {
        return servicio.findAll();
    }

    @GetMapping("pagenation")
    public Page<MotivosAjusteView> ListPage(Pageable pageable) {
        return servicio.findAllPage(pageable);
    }

}

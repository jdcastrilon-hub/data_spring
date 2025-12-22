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

import com.data.data.model.module.compras.TipoDocumento;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.compras.TipoDocumentoService;

@RestController
@RequestMapping("/api/compras/tipodocumento/")
@CrossOrigin(origins = "http://localhost:4200")
public class TipoDocumentoController {

    @Autowired
    private TipoDocumentoService servicio;

    @PostMapping("save")
    public ResponseEntity<ApiResponse<TipoDocumento>> saveCliente(@RequestBody TipoDocumento entity) {
        TipoDocumento objecto = servicio.save(entity);
        ApiResponse<TipoDocumento> response = new ApiResponse<>("ok", "Tipo Documento Creado Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<TipoDocumento> listAjustes() {
        return servicio.findAll();
    }

}

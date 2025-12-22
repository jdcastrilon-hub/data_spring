package com.data.data.controller.compras;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.model.module.compras.Persona;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.compras.PersonaService;

@RestController
@RequestMapping("/api/compras/persona/")
@CrossOrigin(origins = "http://localhost:4200")
public class PersonaController {

    @Autowired
    private PersonaService servicio;

    @PostMapping("save")
    public ResponseEntity<ApiResponse<Persona>> saveCliente(@RequestBody Persona entity) {
        Persona objecto = servicio.save(entity);
        ApiResponse<Persona> response = new ApiResponse<>("ok", "Persona Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}

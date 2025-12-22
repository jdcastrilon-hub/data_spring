package com.data.data.controller.core;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.service.core.EmpresaServiceImpl;
import com.data.data.model.core.Empresas;
import com.data.data.model.core.Numerador;

@RestController
@RequestMapping("/api/core/empresa")
@CrossOrigin(origins = "http://localhost:4200")
public class EmpresaController {

    private final EmpresaServiceImpl servicio;

    public EmpresaController(EmpresaServiceImpl servicio) {
        this.servicio = servicio;
    }

    // Guardar Empresa
    @PostMapping("save")
    public ResponseEntity<Empresas> saveEmpresa(@RequestBody Empresas entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.save(entity));
    }

    @GetMapping("list")
    public List<Empresas> listaEmpresas() {
        return servicio.findAll();
    }

    @GetMapping("numeradornext")
    public Numerador NumeradorNext( @RequestParam(required = false) String numerador) {
        return servicio.numeradorNext(numerador);
    }

}

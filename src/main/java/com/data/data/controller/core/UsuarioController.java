package com.data.data.controller.core;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.service.core.UsuarioService;
import com.data.data.model.core.Usuarios;

@RestController
@RequestMapping("/api/core/usuario")
public class UsuarioController {

    //Instanciamos el servicio de la categoria
    @Autowired
    private UsuarioService servicio;

     //Guardar Articulo
    @PostMapping("save")
    public ResponseEntity<Usuarios> saveUsuario(@RequestBody Usuarios entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.save(entity));
    }

    @GetMapping("list")
    public List<Usuarios> ListUsuarios() {
        return servicio.findAll();
    }

    @GetMapping("login")
    public Usuarios login(
        @RequestParam(required = false) String usuario,
        @RequestParam(required = false) String password) {
        return servicio.login(usuario, password);
    }

}

package com.data.data.controller.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.service.module.bodega.ArticuloService;
import com.data.data.model.module.bodega.ArticuloDTO;
import com.data.data.model.module.bodega.Articulos;
import com.data.data.pojos.bodega.ArticuloSearch;

@RestController
@RequestMapping("/api/bodega/articulo")
@CrossOrigin(origins = "http://localhost:4200")
public class ArticuloController {

    // Instanciamos el servicio de la categoria
    @Autowired
    private ArticuloService servicio;

    // Guardar Articulo
    @PostMapping("save")
    public ResponseEntity<Articulos> saveCliente(@RequestBody Articulos entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.save(entity));
    }

    @GetMapping("list")
    public List<Articulos> ListArticulos() {
        return servicio.findAll();
    }

    @GetMapping("get")
    public Optional<Articulos> getArticuloID(
            @RequestParam(required = false) Integer id) {
        return servicio.findByArticulo(id);
    }

    @GetMapping("getedition")
    public Optional<ArticuloDTO> getArticuloEdicion(
            @RequestParam(required = false) Integer id) {
        return servicio.getEdition(id);
    }

    //Buscar articulo para seleccion de filtro
    @GetMapping("Search")
    public List<ArticuloSearch> BuscarArticulo(String query) {
        return servicio.findArticulosByQuery(query);
    }

}

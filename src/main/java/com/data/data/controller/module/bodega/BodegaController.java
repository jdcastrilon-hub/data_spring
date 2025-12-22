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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.model.module.bodega.Bodegas;
import com.data.data.pojos.bodega.BodegaListView;
import com.data.data.pojos.bodega.BodegaPojo;
import com.data.data.pojos.bodega.StockDisponiblexBodega;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.BodegaService;

@RestController
@RequestMapping("/api/bodega/bodegas")
@CrossOrigin(origins = "http://localhost:4200")
public class BodegaController {

    // Instanciamos el servicio de la categoria
    @Autowired
    private BodegaService servicio;

    // Guardar
    @PostMapping("save")
    public ResponseEntity<ApiResponse<Bodegas>> save(@RequestBody Bodegas entity) {
        Bodegas objecto = servicio.save(entity);
        ApiResponse<Bodegas> response = new ApiResponse<>("ok", "Bodega Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<Bodegas> list() {
        return servicio.findAll();
    }

    @GetMapping("pagenation")
    public Page<BodegaListView> ListPage(Pageable pageable) {
        return servicio.findAllPage(pageable);
    }

    @GetMapping("selection")
    public List<BodegaListView> listSelection() {
        return servicio.findAllSelection();
    }

    @GetMapping("stockDisponiblexBodega")
    public List<StockDisponiblexBodega> stockDisponible(
            @RequestParam(required = false) Integer idArticulo,
            @RequestParam(required = false) Integer idBodega,
            @RequestParam(required = false) Integer idEstado) {
        return servicio.StockDisponibleBodega(idArticulo, idBodega, idEstado);
    }

    @GetMapping("listaxsucursal")
    public List<BodegaPojo> listBodegas(
            @RequestParam(required = false) Integer idsucursal) {
        return servicio.findBySucursal(idsucursal);
    }
}

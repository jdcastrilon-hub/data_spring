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

import com.data.data.interfaces.module.bodega.AjusteStockListArticulos;
import com.data.data.model.module.bodega.AjusteStock;
import com.data.data.pojos.bodega.AjusteStockListView;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.AjusteStockService;

@RestController
@RequestMapping("/api/bodega/ajustestock/")
@CrossOrigin(origins = "http://localhost:4200")
public class AjusteStockController {

    @Autowired
    private AjusteStockService servicio;

    @GetMapping("list")
    public List<AjusteStock> listAjustes() {
        return servicio.findAll();
    }

    @GetMapping("listPaginacion")
    public List<AjusteStockListView> listPaginacion() {
        return servicio.listaPaginacion();
    }

    @PostMapping("save")
    public ResponseEntity<ApiResponse<AjusteStock>> saveCliente(@RequestBody AjusteStock entity) {
        AjusteStock objecto = servicio.save(entity);
        ApiResponse<AjusteStock> response = new ApiResponse<>("ok", "Categoria Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    // Obtener informacion del ajuste de stock por el id_trans
    @GetMapping("getAjusteStockById")
    public Optional<AjusteStock> getAjusteStockID(
            @RequestParam(required = false) Integer id) {
        return servicio.findById(id);
    }

    // Obtener informacion de los articulos del ajuste de stock por el id_trans
    @GetMapping("getArticulosById")
    public List<AjusteStockListArticulos> getArticulosAjusteStockID(
            @RequestParam(required = false) Integer id) {
        return servicio.findArticulosById(id);
    }

}

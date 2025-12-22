package com.data.data.controller.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.data.data.pojos.bodega.NegocioXCategorias;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.NegocioService;
import com.data.data.model.module.bodega.Negocios;

@RestController
@RequestMapping("/api/bodega/negocios")
@CrossOrigin(origins = "http://localhost:4200")
public class NegocioController {

    @Autowired
    private NegocioService servicio;

    // Guardar
    @PostMapping("save")
    public ResponseEntity<ApiResponse<Negocios>> save(@RequestBody Negocios entity) {
        Negocios objecto = servicio.save(entity);
        ApiResponse<Negocios> response = new ApiResponse<>("ok", "Negocio Creado Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Editar
    @PutMapping("update")
    public ResponseEntity<ApiResponse<Negocios>> update(
            @RequestParam(required = false) Integer id,
            @RequestBody Negocios objecto) {

        // Busca la unidad por la llave
        Optional<Negocios> userOptional = servicio.findById(id);
        // Si existe , crea un objeto nuevo y reemplaza los valores por el objecto que
        // entra por parametro
        if (userOptional.isPresent()) {
            System.out.println("objecto existe");
            Negocios userDb = userOptional.get();
            userDb.setIdEmpresa(objecto.getIdEmpresa());
            userDb.setNegocio(objecto.getNegocio());
            userDb.setNombreNegocio(objecto.getNombreNegocio());
            userDb.setLogs(objecto.getLogs());
            userDb.setFechaMod(objecto.getFechaMod());

            ApiResponse<Negocios> response = new ApiResponse<>("ok", "Negocio Modificada Correctamente.", userDb);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        // Si no lo encuentra retorna un NotFound(404)
        ApiResponse<Negocios> response = new ApiResponse<>("error", "El objecto que intenta editar no existe", null);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("delete")
    public ResponseEntity<ApiResponse<Void>> delete(
            @RequestParam(required = false) Integer id) {
        // Busca la categoria por la llave
        Optional<Negocios> userOptional = servicio.findById(id);

        // Si existe eliminarlo
        if (userOptional.isPresent()) {
            servicio.deleteById(id);
            ApiResponse<Void> response = new ApiResponse<>("ok", "Negocio eliminada correctamente.", null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        ApiResponse<Void> errorResponse = new ApiResponse<>("error", "Unidad no encontrada.", null);
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @GetMapping("list")
    public List<Negocios> list() {
        return servicio.findAll();
    }

    @GetMapping("listaCategorias")
    public List<NegocioXCategorias> listNegocioXCategorias() {
        return servicio.negocioxCategorias();
    }

}

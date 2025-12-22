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

import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.UnidadesService;
import com.data.data.model.module.bodega.Unidades;

@RestController
@RequestMapping("/api/bodega/unidades")
@CrossOrigin(origins = "http://localhost:4200")
public class UnidadController {

    // Instanciamos el servicio de la categoria
    @Autowired
    private UnidadesService servicio;

    // Guardar 
    @PostMapping("save")
    public ResponseEntity<ApiResponse<Unidades>> save(@RequestBody Unidades entity) {
        Unidades objUnidades = servicio.save(entity);
        ApiResponse<Unidades> response = new ApiResponse<>("ok", "Unidad Creada Correctamente.", objUnidades);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    //Editar
    @PutMapping("update")
    public ResponseEntity<ApiResponse<Unidades>> update(
            @RequestParam(required = false) Integer id,
            @RequestBody Unidades objecto) {

        // Busca la unidad por la llave
        Optional<Unidades> userOptional = servicio.findById(id);
        // Si existe , crea un objeto nuevo y reemplaza los valores por el objecto que
        // entra por parametro
        if (userOptional.isPresent()) {
            System.out.println("objecto existe");
            Unidades userDb = userOptional.get();
            userDb.setCodUnidad(objecto.getCodUnidad());
            userDb.setNomUnidad(objecto.getNomUnidad());
            userDb.setEsPaquete(objecto.getEsPaquete());
            userDb.setConvertUnidad(objecto.getConvertUnidad());
            userDb.setLogs(objecto.getLogs());
            userDb.setFechaMod(objecto.getFechaMod());

            ApiResponse<Unidades> response = new ApiResponse<>("ok", "Unidad Modificada Correctamente.", userDb);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        // Si no lo encuentra retorna un NotFound(404)
        ApiResponse<Unidades> response = new ApiResponse<>("error", "El objecto que intenta editar no existe", null);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("list")
    public List<Unidades> list() {
        return servicio.findAll();
    }

    @DeleteMapping("delete")
    public ResponseEntity<ApiResponse<Void>> delete(
            @RequestParam(required = false) Integer id) {
        // Busca la categoria por la llave
        Optional<Unidades> userOptional = servicio.findById(id);

        // Si existe eliminarlo
        if (userOptional.isPresent()) {
            servicio.deleteById(id);
            ApiResponse<Void> response = new ApiResponse<>("ok", "Unidad eliminada correctamente.", null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        ApiResponse<Void> errorResponse = new ApiResponse<>("error", "Unidad no encontrada.", null);
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

}

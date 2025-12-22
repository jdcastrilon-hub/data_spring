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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.data.data.pojos.bodega.CategoriaListView;
import com.data.data.pojos.core.ApiResponse;
import com.data.data.service.module.bodega.CategoriaService;
import com.data.data.model.module.bodega.Categorias;

@RestController
@RequestMapping("/api/bodega/categoria")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoriaController {

    // Instanciamos el servicio de la categoria
    @Autowired
    private CategoriaService servicio;

    // Guardar Categoria
    @PostMapping("save")
    public ResponseEntity<ApiResponse<Categorias>> saveCliente(@RequestBody Categorias entity) {
        Categorias objecto = servicio.save(entity);
        ApiResponse<Categorias> response = new ApiResponse<>("ok", "Categoria Creada Correctamente.", objecto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @GetMapping("list")
    public List<Categorias> ListCategorias() {
        return servicio.findAll();
    }

    @GetMapping("listxEmpresa")
    public List<Categorias> ListCategoriasxEmpresa(
            @RequestParam(required = false) Integer codEmp) {
        return servicio.findAllxEmpresa(codEmp);
    }

    @GetMapping("pagenation")
    public Page<CategoriaListView> ListPage(Pageable pageable) {
        System.out.println("page " + pageable.getPageSize());
        return servicio.findAllPage(pageable);
    }

    @PutMapping("update")
    public ResponseEntity<ApiResponse<Categorias>> update(
            @RequestParam(required = false) Integer id,
            @RequestBody Categorias objecto) {

        // Busca la categoria por la llave
        Optional<Categorias> userOptional = servicio.findByCategoria(id);
        System.out.println("******************************");
        // Si existe , crea un objeto nuevo y reemplaza los valores por el objecto que
        // entra por parametro
        if (userOptional.isPresent()) {
            System.out.println("objecto existe");
            Categorias userDb = userOptional.get();
            userDb.setNomCategoria(objecto.getNomCategoria());
            userDb.setEstado(objecto.getEstado());
            userDb.setLogs(objecto.getLogs());
            userDb.setFechaMod(objecto.getFechaMod());
            userDb.actualizarSubCategorias(objecto.getSubCategorias());

            servicio.save(userDb);
            ApiResponse<Categorias> response = new ApiResponse<>("ok", "Unidad Modificada Correctamente.", userDb);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        // Si no lo encuentra retorna un NotFound(404)
        ApiResponse<Categorias> response = new ApiResponse<>("error", "El objecto que intenta editar no existe", null);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("delete")
    public ResponseEntity<ApiResponse<Void>> delete(
            @RequestParam(required = false) Integer id) {
        // Busca la categoria por la llave
        Optional<Categorias> userOptional = servicio.findByCategoria(id);

        // Si existe eliminarlo
        if (userOptional.isPresent()) {
            servicio.deleteBycod_Categoria(id);
            ApiResponse<Void> response = new ApiResponse<>("ok", "Categoria eliminada correctamente.", null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        ApiResponse<Void> errorResponse = new ApiResponse<>("error", "Categoria no encontrada.", null);
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @GetMapping("getCategoriaById")
    public Optional<Categorias> getCategoriaID(
            @RequestParam(required = false) Integer id) {
        return servicio.findByCategoria(id);
    }

}

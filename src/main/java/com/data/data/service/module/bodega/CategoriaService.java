package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.data.data.model.module.bodega.Categorias;
import com.data.data.pojos.bodega.CategoriaListView;

public interface CategoriaService {

    // Lista Completa
    List<Categorias> findAll();

    // Lista con paginacion Paginacion
    Page<CategoriaListView> findAllPage(Pageable pageable);

    // Lista Completa x empresa
    List<Categorias> findAllxEmpresa(Integer codEmp);

    // Guardar y editar
    Categorias save(Categorias objecto);

    void deleteBycod_Categoria(Integer IDCategoria);

    // Buscar Categoria por llaves
    Optional<Categorias> findByCategoria(Integer IDCategoria);

}

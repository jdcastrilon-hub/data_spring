package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.data.data.model.module.bodega.MotivoAjusteStock;
import com.data.data.pojos.bodega.MotivosAjusteView;
import com.data.data.pojos.bodega.NegocioXCategorias;

public interface MotivoAjusteService {
    // Lista Completa
    List<MotivoAjusteStock> findAll();

    // Lista con paginacion Paginacion
    Page<MotivosAjusteView> findAllPage(Pageable pageable);

    // Guardar y editar
    MotivoAjusteStock save(MotivoAjusteStock objecto);

    // Eliminar por llaves
    void deleteById(Integer id);

    // Buscar por llaves
    Optional<MotivoAjusteStock> findById(Integer id);

    // Lista Negocios x Categorias
    List<NegocioXCategorias> negocioxCategorias();
}

package com.data.data.service.module.bodega;

import java.util.List;
import java.util.Optional;

import com.data.data.model.module.bodega.ArticuloDTO;
import com.data.data.model.module.bodega.Articulos;
import com.data.data.pojos.bodega.ArticuloSearch;

public interface ArticuloService {
    // Lista Completa
    List<Articulos> findAll();

    // Lista ordenada de mayor a menor , con top 100
    List<Articulos> findAllTop100();

    // Guardar y editar
    Articulos save(Articulos objecto);

    void deleteByIdArticulo(Integer IdArticulo);

    // Buscar Categoria por llaves
    Optional<Articulos> findByArticulo(Integer IdArticulo);

    Optional<ArticuloDTO> getEdition(Integer IdArticulo);

    //Adicionales
    // Buscar por "like" para autocompletar
    // Busca  Por codigo o nombre , para una bodega especifica
    List<ArticuloSearch> findArticulosByQuery(String Query);
}

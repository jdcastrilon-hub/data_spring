package com.data.data.repository.module.bodega;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.data.data.model.module.bodega.Articulos;
import com.data.data.pojos.bodega.ArticuloSearch;

public interface ArticuloRepository extends JpaRepository<Articulos, Integer> {

    @Query(nativeQuery = true, value = """
                select  a.id_articulo AS idArticulo,
                a.cod_articulo AS codArticulo,
                a.nom_articulo AS nomArticulo  from m_articulos  a
                where
                (UPPER(a.cod_articulo) LIKE UPPER(CONCAT('%', :query,'%')) OR
                UPPER(a.nom_articulo) LIKE UPPER(CONCAT('%', :query,'%')))
                ORDER BY a.nom_articulo
                LIMIT 20
                  """)
    List<ArticuloSearch> findArticulosByQuery(
            @Param("query") String query);

}

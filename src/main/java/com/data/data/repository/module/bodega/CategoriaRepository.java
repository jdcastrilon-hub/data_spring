package com.data.data.repository.module.bodega;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.data.data.model.module.bodega.Categorias;
import com.data.data.pojos.bodega.CategoriaListView;

public interface CategoriaRepository extends JpaRepository<Categorias, Integer> {

    @Query(nativeQuery = true, value = """
            SELECT a.* FROM
            m_categorias a where a.id_emp=:empresa and estado='A'
            """)
    List<Categorias> findAllxEmpresa(@Param("empresa") Integer empresa);

    @Query("SELECT a FROM Categorias a where a.idEmpresa=:empresa and (a.codCategoria like CONCAT('%', :valor, '%') or a.nomCategoria like CONCAT('%', :valor, '%'))")
    List<Categorias> findAllPorLike(@Param("empresa") String empresa, @Param("valor") String valor);

    /* Lista Categorias por paginas */
    @Query(nativeQuery = true, value = """
            select id            AS Id,
                   cod_categoria AS Categoria,
                   nom_categoria AS NomCategoria,
                   fecha_mod     AS FechaMod
            from m_categorias
            ORDER BY
                fecha_mod DESC
                """)
    Page<CategoriaListView> findAllPage(Pageable pageable);

}

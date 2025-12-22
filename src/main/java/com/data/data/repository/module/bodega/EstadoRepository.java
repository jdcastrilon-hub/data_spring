package com.data.data.repository.module.bodega;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.data.data.interfaces.module.bodega.EstadosListView;
import com.data.data.model.module.bodega.Estados;

public interface EstadoRepository extends JpaRepository<Estados, Integer> {

    /* Lista Estados para Combox */
    @Query(nativeQuery = true, value = """
            select
            id                AS Id,
            cod_estado        AS CodEstado,
            nom_estado        AS NomEstado,
            fecha_mod         AS FechaMod
            from m_estados
            ORDER BY
                fecha_mod DESC
                """)
    List<EstadosListView> findAllSelection();

}

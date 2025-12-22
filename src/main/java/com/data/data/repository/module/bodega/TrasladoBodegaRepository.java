package com.data.data.repository.module.bodega;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.data.data.interfaces.module.bodega.TrasladoBodegaListView;
import com.data.data.model.module.bodega.TrasladoBodega;


public interface TrasladoBodegaRepository extends JpaRepository<TrasladoBodega, Integer> {

    /* Paginacion de registros traslado */
    @Query(nativeQuery = true, value = """
                 SELECT
                id_trans AS idTrans,
                nro_docum AS nroDocum,
                fecha_movimiento AS fechaMovimiento
            FROM
                t_trasladobodega
            ORDER BY
                fecha_mod DESC
                """)
    Page<TrasladoBodegaListView> findAllPage(Pageable pageable);
}

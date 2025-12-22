package com.data.data.repository.module.bodega;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.data.data.interfaces.module.bodega.AjusteStockListArticulos;
import com.data.data.model.module.bodega.AjusteStock;
import com.data.data.pojos.bodega.AjusteStockListView;

public interface AjusteStockRepository extends JpaRepository<AjusteStock, Integer> {

    // Lista de ajustes de Stock para paginacion
    @Query(nativeQuery = true, value = """
                 SELECT
                id_trans AS idTrans,
                nro_docum AS nroDocum,
                fecha_movimiento AS fechaMovimiento
            FROM
                t_ajustestock
            ORDER BY
                fecha_mod DESC
                """)
    List<AjusteStockListView> findPaginacion();

    // Consulta de Articulos por ID de ajuste
    @Query(nativeQuery = true, value = """
            select B.id_articulo AS Id,
            B.cod_articulo       AS CodArticulo,
            B.nom_articulo       AS NomArticulo
            from td_ajustestock A
            inner join m_articulos B on A.id_articulo=B.id_articulo
            where A.id_trans=:idTrans
                            """)
    List<AjusteStockListArticulos> findArticulosById(@Param("idTrans") Integer idTrans);
}

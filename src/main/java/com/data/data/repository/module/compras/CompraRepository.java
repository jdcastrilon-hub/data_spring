package com.data.data.repository.module.compras;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.data.data.model.module.compras.Compra;
import com.data.data.pojos.bodega.StockDisponiblexBodega;

public interface CompraRepository  extends JpaRepository<Compra, Integer> {

        /*
         * funcion compra Disponible x bodega y estado
         */
        @Query(nativeQuery = true, value = """
                        select
                        s.id                 AS IdArticulo ,
                        s.codigo_articulo    AS CodArticulo,
                        s.nombre_articulo    AS NomArticulo ,
                        s.ubicacion          AS Ubicacion,
                        s.lote               AS Lote,
                        s.stock              AS Stock,
                        s.costo              AS Costo
                        from stockdisponiblexBodega(:idArticulo,:idBodega,:idEstado,:idProveedor) AS s
                        """)
        List<StockDisponiblexBodega> StockDisponiblexBodegaxEstado(
                        @Param("idArticulo") Integer idArticulo,
                        @Param("idBodega") Integer idBodega,
                        @Param("idEstado") Integer idEstado,
                        @Param("idProveedor") Integer idProveedor);

}

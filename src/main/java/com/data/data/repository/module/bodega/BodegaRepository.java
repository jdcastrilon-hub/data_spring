package com.data.data.repository.module.bodega;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.data.data.model.module.bodega.Bodegas;
import com.data.data.model.reports.InventarioxBodega;
import com.data.data.pojos.bodega.BodegaListView;
import com.data.data.pojos.bodega.BodegaPojo;
import com.data.data.pojos.bodega.StockDisponiblexBodega;

public interface BodegaRepository extends JpaRepository<Bodegas, Integer> {

        /*
         * funcion stock Disponible x bodega y estado
         */
        @Query(nativeQuery = true, value = """
                        select
                        s.id                 AS IdArticulo ,
                        s.codigo_articulo    AS CodArticulo,
                        s.nombre_articulo    AS NomArticulo ,
                        s.ubicacion          AS Ubicacion,
                        s.lote               AS Lote,
                        s.stock              AS Stock
                        from stockdisponiblexBodega(:idArticulo,:idBodega,:idEstado) AS s
                        """)
        List<StockDisponiblexBodega> StockDisponiblexBodegaxEstado(
                        @Param("idArticulo") Integer idArticulo,
                        @Param("idBodega") Integer idBodega,
                        @Param("idEstado") Integer idEstado);

        /* Lista Bodegas por sucursal */
        @Query(nativeQuery = true, value = """
                        SELECT id       AS Id,
                        cod_bodega      AS CodBodega,
                        nom_bodega      AS NomBodega
                        FROM m_bodegas
                        where id_sucursal=:idSucursal
                        ORDER BY 3 ASC
                        """)
        List<BodegaPojo> ListBodegasXSucursal(
                        @Param("idSucursal") Integer idSucursal);

        /* Reporte Inventario x bodegas para reporte Ireport */
        @Query(nativeQuery = true, value = """
                        select
                        a.bodega			 as Bodega,
                        a.cod_articulo                   as CodArticulo,
                        a.nom_articulo                   as NomArticulo,
                        a.estado			 as Estado,
                        a.unidad 			 as Unidad,
                        a.cantidad	                 as Cantidad
                        from reporte_inventarioxBodega(1) as a
                        """)
        List<InventarioxBodega> InventarioxBodega();

        /* Reporte Inventario x bodegas para reporte por pantalla */
        @Query(nativeQuery = true, value = """
                        select
                        a.bodega			 as Bodega,
                        a.cod_articulo                   as CodArticulo,
                        a.nom_articulo                   as NomArticulo,
                        a.estado			 as Estado,
                        a.unidad 			 as Unidad,
                        a.cantidad	                 as Cantidad
                        from reporte_inventarioxBodega(1) as a
                        """)
        Page<InventarioxBodega> InventarioxBodegaPage(Pageable pageable);

        /* Lista Bodegas por paginas */
        @Query(nativeQuery = true, value = """
                        select
                        id                AS Id,
                        cod_bodega        AS CodBodega,
                        nom_bodega        AS NomBodega,
                        fecha_mod         AS FechaMod
                        from m_bodegas
                        ORDER BY
                            fecha_mod DESC
                            """)
        Page<BodegaListView> findAllPage(Pageable pageable);

        /* Lista Bodegas para Combox*/
        @Query(nativeQuery = true, value = """
                        select
                        id                AS Id,
                        cod_bodega        AS CodBodega,
                        nom_bodega        AS NomBodega,
                        fecha_mod         AS FechaMod
                        from m_bodegas 
                        ORDER BY
                            fecha_mod DESC
                            """)
        List<BodegaListView> findAllSelection();

}

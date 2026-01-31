package com.data.data.repository.module.compras;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.data.data.interfaces.module.compras.CiudadesListView;
import com.data.data.interfaces.module.compras.ProveedorSearch;
import com.data.data.model.module.compras.Proveedor;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    // Métodos personalizados, ej:
    // Optional<Proveedor> findByCodigoTitular(String codigoTitular);

    // Consulta de Articulos por ID de ajuste
    @Query(nativeQuery = true, value = """
            select id_ciudad     AS IdCiudad,
                   cod_ciudad    AS CodCiudad,
                   nom_ciudad    AS NomCiudad
                   from m_ciudades
                             """)
    List<CiudadesListView> ListCiudades();

    @Query(nativeQuery = true, value = """
            select
            a.id_proveedor as IdProveedor,
            a.id_persona as IdPersona,
            a.cod_tit    as Codtit,
            a.razon_social as NombreCompleto
            from m_proveedores a
            where
            (UPPER(a.cod_tit) LIKE UPPER(CONCAT('%', :query,'%')) OR
            UPPER(a.razon_social) LIKE UPPER(CONCAT('%', :query,'%')))
            ORDER BY a.razon_social
            LIMIT 20 """)
    List<ProveedorSearch> findProveedorByQuery(
            @Param("query") String query);
}
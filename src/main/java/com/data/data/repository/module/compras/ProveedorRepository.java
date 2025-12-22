package com.data.data.repository.module.compras;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.data.data.interfaces.module.compras.CiudadesListView;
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
}
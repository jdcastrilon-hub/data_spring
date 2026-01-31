package com.data.data.repository.core;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.data.data.model.core.Empresas;
import com.data.data.model.core.Numerador;

public interface EmpresaRepository extends CrudRepository<Empresas, Integer> {

    /**
     * Consulta nativa para obtener el siguiente valor de la secuencia
     * 'numerador_factura'.
     * Esta sintaxis es típica de PostgreSQL. Si usas otra DB (ej. MySQL/SQL
     * Server),
     * ajusta la sintaxis de la consulta nativa.
     */
    @Query(value = "SELECT COALESCE((last_value + increment_by),1) AS next_value\n" + //
            "FROM pg_sequences\n" + //
            "WHERE sequencename =:numerador ", nativeQuery = true)
    Numerador NumeradorNext(@Param("numerador") String numerador);

    @Query(value = "SELECT nextval(:numerador) AS next_value", nativeQuery = true)
    Numerador NumeradorNextReal(@Param("numerador") String numerador);

}

package com.data.data.repository.module.compras;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.data.data.interfaces.module.compras.PersonaSearch;
import com.data.data.model.module.compras.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    @Query(nativeQuery = true, value = """
            select 
            a.id_persona as IdPersona,
            a.cod_tit    as Codtit,
            a.nombre_completo as NombreCompleto
            from m_personas a
            where
            (UPPER(a.cod_tit) LIKE UPPER(CONCAT('%', :query,'%')) OR
            UPPER(a.nombre_completo) LIKE UPPER(CONCAT('%', :query,'%')))
            ORDER BY a.nombre_completo
            LIMIT 20
                              """)
    List<PersonaSearch> findPersonaByQuery(
            @Param("query") String query);
}
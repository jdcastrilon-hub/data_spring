package com.data.data.repository.module.bodega;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.data.data.model.module.bodega.MotivoAjusteStock;
import com.data.data.pojos.bodega.MotivosAjusteView;

public interface MotivoAjusteRepository extends JpaRepository<MotivoAjusteStock, Integer> {

    @Query(nativeQuery = true, value = """
                        SELECT id    AS Id,
                        cod_motivo   AS Motivo,
                        nom_motivo   AS NombreMotivo,
                        fecha_mod AS FechaMod 
                        FROM m_motivoajuste
                        ORDER BY
                            fecha_mod DESC
                            """)
    Page<MotivosAjusteView> findAllPage(Pageable pageable);
}

package com.data.data.repository.module.bodega;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.data.data.interfaces.impuestos.ImpuestoCombo;
import com.data.data.model.module.impuesto.TasaImpuesto;

public interface TasaImpuestoRepository extends JpaRepository<TasaImpuesto, Integer> {
   
    // Lista de impuestos
    @Query(nativeQuery = true, value = """
                select id as Id,
                tasa_impu as TasaImpuesto,
                cast((porc_tasa/100) as float) as Porcentaje,
                nombre_tasa as Descripcion 
                from m_impuesto 
                order by 3
                """)
    List<ImpuestoCombo> findImpuestos();
}

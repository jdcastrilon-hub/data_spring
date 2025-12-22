package com.data.data.model.module.impuesto;

import java.time.LocalDateTime;
import java.util.List;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import org.hibernate.annotations.Type;

import com.data.data.model.core.Auditoria;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_impuesto")
@Data
@NoArgsConstructor
public class TasaImpuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_tipo")
    private Integer tipoImpuesto;

    @Column(name = "tasa_impu", length = 10)
    private String tasaImpuesto;

    @Column(name = "nombre_tasa", length = 50)
    private String descripcionTasa;

    @Column(name = "es_exenta", length = 2)
    private String exenta;

    @Column(name = "porc_tasa")
    private Double porcentaje;

    @Column(name = "imp_minimo")
    private Double minimoImporte;

    @Column(name = "cuenta_vta", length = 15)
    private String cuentaVenta;

    @Column(name = "cuenta_cmp", length = 15)
    private String cuentaCompra;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

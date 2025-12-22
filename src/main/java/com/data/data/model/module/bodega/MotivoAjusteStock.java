package com.data.data.model.module.bodega;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.Type;

import com.data.data.model.core.Auditoria;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_motivoajuste")
@Data
@NoArgsConstructor
public class MotivoAjusteStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idMotivo; // [PK]

    @Column(name = "cod_motivo", length = 10, nullable = false)
    private String codMotivo;

    @Column(name = "nom_motivo", length = 80, nullable = false)
    private String nomMotivo;

    @Column(name = "signo", nullable = false)
    private Integer signo;

    @Column(name = "activo", length = 2, nullable = false)
    private String activo;

    @Column(name = "cta_inventario", length = 15, nullable = false)
    private String ctaInventario;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

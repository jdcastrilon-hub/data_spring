package com.data.data.model.module.bodega;

import java.time.LocalDateTime;
import java.util.List;

import com.data.data.model.core.Auditoria;

import io.swagger.v3.oas.annotations.media.Schema;
import io.hypersistence.utils.hibernate.type.json.JsonType;
import org.hibernate.annotations.Type; 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_unidades")
@Data
@NoArgsConstructor
public class Unidades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(description = "Código único de la unidad (ej. 'PAQ10').", example = "PAQ26")
    @Column(name = "cod_unidad", length = 10)
    private String codUnidad;

    @Column(name = "nom_unidad", length = 50)
    private String nomUnidad;

    @Column(name = "es_paquete", length = 2)
    private String esPaquete;

    @Column(name = "convuni")
    private Integer convertUnidad;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

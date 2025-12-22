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
@Table(name = "m_estados")
@Data
@NoArgsConstructor
public class Estados {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cod_estado", length = 20, nullable = false, unique = true)
    private String codEstado;

    @Column(name = "nom_estado", length = 80, nullable = false)
    private String nomEstado;

    @Column(name = "activo", length = 2, nullable = false)
    private String activo;

    @Column(name = "loteable", length = 2, nullable = false)
    private String loteable;

    @Column(name = "tiene_ubicaciones", length = 2, nullable = false)
    private String tieneUbicaciones;

    @Column(name = "unidades_negativas", length = 2, nullable = false)
    private String unidadesNegativas;

    @Column(name = "obervacion", length = 250, nullable = false)
    private String obervacion;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

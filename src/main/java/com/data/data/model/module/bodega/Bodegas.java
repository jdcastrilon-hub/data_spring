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
@Table(name = "m_bodegas")
@Data
@NoArgsConstructor
public class Bodegas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_sucursal")
    private int idSucusal;

    @Column(name = "cod_bodega", length = 20)
    private String codBodega;

    @Column(name = "nom_bodega", length = 20)
    private String nomBodega;

    @Column(name = "principal", length = 2)
    private String bodegaPrincipal;

    @Column(name = "tiene_ubicaciones", length = 2)
    private String manejaUbicaciones;

    @Column(name = "activo", length = 2)
    private String activo;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

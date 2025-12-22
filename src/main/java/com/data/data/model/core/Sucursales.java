package com.data.data.model.core;

import java.time.LocalDateTime;
import java.util.List;
import org.hibernate.annotations.Type;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_sucursales", uniqueConstraints = @UniqueConstraint(columnNames = { "id_emp", "cod_sucursal" }))
@Data
@NoArgsConstructor
public class Sucursales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_emp")
    private int idEmpresa;

    @Column(name = "cod_sucursal", length = 20)
    private String codSucursal;

    @Column(name = "nom_sucursal", length = 80)
    private String nomSucursal;

    @Column(name = "id_ciudad")
    private int idCiudad;

    @Column(name = "direccion", length = 60)
    private String direccion;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "activo", length = 2, nullable = false)
    private String activo;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

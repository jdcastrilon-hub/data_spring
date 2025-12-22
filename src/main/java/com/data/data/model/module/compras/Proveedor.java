package com.data.data.model.module.compras;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.Type;

import com.data.data.model.core.Auditoria;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "m_proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proveedor {

    // El ID de Proveedor es el mismo que el ID de Persona (Foreign Key as Primary
    // Key)
    @Id
    @Column(name = "id_proveedor")
    private Long id; // Este campo será mapeado automáticamente al id_persona

    @OneToOne
    @MapsId // Indica que id_proveedor es también la Foreign Key (id_persona)
    @JoinColumn(name = "id_persona")
    private Persona persona;

    @Column(name = "cod_tit", length = 50, nullable = false, unique = true)
    private String codigoTitular; // Mapeado a cod_tit. Nota: La tabla Persona ya tiene un cod_tit, pero si esta
                                  // columna es necesaria para el Proveedor, se mantiene.

    @Column(name = "razon_social", length = 150, nullable = false)
    private String razonSocial;

    @Column(name = "regimen", length = 20, nullable = false)
    private String regimen;

    @Column(name = "activo", length = 2, nullable = false)
    private String activo;

    @Column(name = "observacion", length = 250, nullable = false)
    private String observacion;

    @Column(name = "fecha_mod", nullable = false)
    private LocalDateTime fechaMod;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;
}
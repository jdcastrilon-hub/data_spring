package com.data.data.model.module.bodega;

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
@Table(name = "m_negocios")
@Data
@NoArgsConstructor
public class Negocios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_emp")
    private Integer idEmpresa;

    @Column(name = "cod_negocio", length = 10)
    private String negocio;

    @Column(name = "nom_negocio", length = 10)
    private String nombreNegocio;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

package com.data.data.model.core;

import java.time.LocalDateTime;
import java.util.List;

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
@Table(name = "m_empresa")
@Data
@NoArgsConstructor
public class Empresas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_emp;

    @Column(name = "nom_emp", length = 50)
    private String nomEmp;

    @Column(name = "razon_social", length = 50)
    private String razonSocial;

    @Column(name = "cod_doc", length = 5)
    private String codDoc;

    @Column(name = "nit", length = 20)
    private String nit;

    @Column(name = "direccion", length = 50)
    private String direccion;

    @Column(name = "cod_ciudad")
    private int codCiudad;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "correo", length = 50)
    private String correo;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

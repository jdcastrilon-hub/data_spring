package com.data.data.model.module.compras;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.Type;

import com.data.data.model.core.Auditoria;

import io.hypersistence.utils.hibernate.type.json.JsonType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "m_personas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // SERIAL en PostgreSQL
    @Column(name = "id_persona")
    private Long idPersona;

    @Column(name = "id_tipodoc", length = 50, nullable = false, unique = true)
    private Integer idTipoDoc;

    @Column(name = "cod_tit", length = 50, nullable = false, unique = true)
    private String codigoTitular; // Se mapea a cod_tit

    @Column(name = "nombres", length = 60, nullable = false)
    private String nombres;

    @Column(name = "apellidos", length = 60, nullable = false)
    private String apellidos;

    @Column(name = "nombre_completo", length = 120, nullable = false)
    private String nombreCompleto;

    @Column(name = "sexo", length = 2)
    private String sexo;

    @Column(name = "fec_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "direccion", length = 50)
    private String direccion;

    @Column(name = "telefono", length = 60)
    private String telefono;

    @Column(name = "mail", length = 60)
    private String email;

    @Column(name = "id_ciudad", nullable = false)
    private Integer idCiudad;

    @Column(name = "fecha_mod", nullable = false)
    private LocalDateTime fechaMod;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;
}
package com.data.data.model.core;

import java.time.LocalDateTime;
import java.util.List;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import org.hibernate.annotations.Type; 

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "md_usuarios")
@Data
@NoArgsConstructor
public class Usuarios {

    @Id
    @Column(name = "usuario", length = 16)
    private String usuario;

    @Column(name = "nom_usuario", length = 100)
    private String nomUsuario;

    @Column(name = "cod_documento", length = 20)
    private String codDocumento;

    @Column(name = "passowrd", length = 16)
    private String passowrd;

    @Column(name = "activo", length = 1)
    private String activo;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

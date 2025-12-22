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
import java.time.LocalDateTime;

@Entity
@Table(name = "m_tipodocumentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoDocumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cod_tipodoc", length = 5, nullable = false, unique = true)
    private String codigoTipoDocumento; 

    @Column(name = "nom_tipodoc", length = 50, nullable = false)
    private String nombreTipoDocumento; 

    @Column(name = "fecha_mod", nullable = false)
    private LocalDateTime fechaMod;
}
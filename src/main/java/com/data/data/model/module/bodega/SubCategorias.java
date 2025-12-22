package com.data.data.model.module.bodega;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_subcategorias")
@Data
@NoArgsConstructor
public class SubCategorias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    @JsonBackReference
    private Categorias categoria;

    @Column(name = "cod_subcategoria", length = 15)
    private String codSubCategoria;

    @Column(name = "nom_subcategoria", length = 50)
    private String nomSubCategoria;


}

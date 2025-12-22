package com.data.data.model.module.bodega;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import org.hibernate.annotations.Type; 

import com.data.data.model.core.Auditoria;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_categorias")
@Data
@NoArgsConstructor
public class Categorias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_emp")
    private int idEmpresa;

    @Column(name = "cod_categoria", length = 15)
    private String codCategoria;

    @Column(name = "nom_categoria", length = 50)
    private String nomCategoria;

    @Column(name = "estado", length = 50)
    private String estado;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<SubCategorias> subCategorias;

    public void addSubCategoria(SubCategorias sub) {
        sub.setCategoria(this);
        this.subCategorias.add(sub);
    }

    public void actualizarSubCategorias(List<SubCategorias> nuevasSubCategorias) {
        if (this.subCategorias == null) {
            this.subCategorias = new ArrayList<>();
        }

        // Elimina las subcategorías que ya no están
        this.subCategorias.removeIf(subExistente -> nuevasSubCategorias.stream()
                .noneMatch(subNueva -> subNueva.getId() != null && subNueva.getId().equals(subExistente.getId())));

        // Agrega o actualiza las nuevas
        for (SubCategorias subNueva : nuevasSubCategorias) {
            subNueva.setCategoria(this); // mantiene relación bidireccional

            boolean yaExiste = this.subCategorias.stream().anyMatch(
                    subExistente -> subExistente.getId() != null && subExistente.getId().equals(subNueva.getId()));

            if (!yaExiste) {
                this.subCategorias.add(subNueva);
            }
        }
    }
}

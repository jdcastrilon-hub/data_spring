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
@Table(name = "m_articulos")
@Data
@NoArgsConstructor
public class Articulos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_articulo;

    @Column(name = "cod_articulo", length = 30)
    private String codArticulo;

    @Column(name = "nom_articulo", length = 100)
    private String nomArticulo;

    @Column(name = "id_negocio")
    private Integer idNegocio;

    @Column(name = "id_subcategoria")
    private Integer idsubCategoria;

    @Column(name = "id_categoria")
    private Integer idCategoria;

    @Column(name = "activo_stock", length = 1)
    private String activoStock;

    @Column(name = "stock_min")
    private Integer stockMin;

    @Column(name = "stock_max")
    private Integer stockMax;

    @Column(name = "activo_comercial", length = 1)
    private String activoComercial;

    @Column(name = "id_ref")
    private Integer idRef;

    @Column(name = "id_unidad")
    private Integer idunidad;

    @Column(name = "grupo_contable", length = 20)
    private String grupoContable;

    @Column(name = "id_costeo")
    private Integer idCosteo;

    @Column(name = "cta_inventario", length = 15)
    private String cuentaInventario;

    @Column(name = "id_impuesto")
    private Integer idImpuesto;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    @Column(name = "fecha_mod")
    private LocalDateTime fechaMod;

}

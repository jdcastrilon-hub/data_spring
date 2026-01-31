package com.data.data.model.module.compras;

import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "td_compras")
@Data
@NoArgsConstructor
@Getter
@Setter
public class CompraDetalle {

    @EmbeddedId
    private CompraDetalleId id;

    // Relación Many-to-One con T_compras (Cabecera)
    // El campo 'id_trans' es parte de la clave compuesta.
    @MapsId("idTrans") 
    @ManyToOne
    @JoinColumn(name = "id_trans", referencedColumnName = "id_trans")
    @JsonIgnore
    private Compra cabecera;

    @Column(name = "ref_compras", length = 100, nullable = false)
    private String refCompras;

    @Column(name = "codigo_barras", length = 50, nullable = false)
    private String codigoBarras;

    @Column(name = "costo_unit", nullable = false, precision = 14, scale = 2)
    private BigDecimal costoUnit;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "id_lote", nullable = false)
    private Integer idLote;    

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "impuesto1", length = 6, nullable = false)
    private String impuesto1;

    @Column(name = "id_tasaimp1", nullable = false)
    private Integer idTasaimp1;

    @Column(name = "valor_impuesto1", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorImpuesto1;

    @Column(name = "impuesto2", length = 6, nullable = false)
    private String impuesto2;

    @Column(name = "id_tasaimp2", nullable = false)
    private Integer idTasaimp2;

    @Column(name = "valor_impuesto2", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorImpuesto2;

    @Column(name = "impuesto3", length = 6, nullable = false)
    private String impuesto3;

    @Column(name = "id_tasaimp3", nullable = false)
    private Integer idTasaimp3;

    @Column(name = "valor_impuesto3", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorImpuesto3;

    @Column(name = "costo_total", nullable = false, precision = 14, scale = 2)
    private BigDecimal costoTotal;

    @Column(name = "importe", nullable = false, precision = 14, scale = 2)
    private BigDecimal importeTotal;
}

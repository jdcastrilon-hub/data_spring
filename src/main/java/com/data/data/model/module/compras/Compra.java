package com.data.data.model.module.compras;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Type;

import com.data.data.model.core.Auditoria;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_compras")
@Data
@NoArgsConstructor

public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trans")
    private Integer idTrans;

    @Column(name = "id_emp", nullable = false)
    private Integer idEmp;

    @Column(name = "id_proveedor", nullable = false)
    private Integer idProveedor;

    @Column(name = "fec_doc", nullable = false)
    private LocalDate fecDoc;

    @Column(name = "documento", length = 16, nullable = false)
    private String documento;

    @Column(name = "nro_docum", nullable = false)
    private Integer nroDocum;

    @Column(name = "factura", length = 30, nullable = false)
    private String factura;

    @Column(name = "id_pago", nullable = false)
    private Integer idPago;

    @Column(name = "fec_venc", nullable = false)
    private LocalDate fecVenc;

    @Column(name = "ingresa_bodega", length = 2, nullable = false)
    private String ingresaBodega;

    @Column(name = "id_bodega", nullable = false)
    private Integer idBodega;

    @Column(name = "id_estado", nullable = false)
    private Integer idEstado;

    @Column(name = "vista", length = 16, nullable = false)
    private String vista;

    @Column(name = "imp_neto", nullable = false, precision = 14, scale = 2)
    private BigDecimal impNeto;

    @Column(name = "imp_descuento", nullable = false, precision = 14, scale = 2)
    private BigDecimal impDescuento;

    @Column(name = "imp_total", nullable = false, precision = 14, scale = 2)
    private BigDecimal impTotal;

    @Column(name = "observaciones", length = 250, nullable = false)
    private String observaciones;

    @Column(name = "impuesto1", length = 6, nullable = false)
    private String impuesto1;

    @Column(name = "valor_impuesto1", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorImpuesto1;

    @Column(name = "impuesto2", length = 6, nullable = false)
    private String impuesto2;

    @Column(name = "valor_impuesto2", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorImpuesto2;

    @Column(name = "impuesto3", length = 6, nullable = false)
    private String impuesto3;

    @Column(name = "valor_impuesto3", nullable = false, precision = 14, scale = 2)
    private BigDecimal valorImpuesto3;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_trans")
    private List<CompraDetalle> detalles = new ArrayList<>();

    @Column(name = "fecha_mod", nullable = false)
    private LocalDateTime fechaMod;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

}

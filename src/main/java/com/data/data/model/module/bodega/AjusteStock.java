package com.data.data.model.module.bodega;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.data.data.model.core.Auditoria;
import org.hibernate.annotations.Type;
import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_ajustestock")
@Data
@NoArgsConstructor
public class AjusteStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trans")
    private Integer idTrans;

    @Column(name = "id_bodega", nullable = false)
    private Integer idBodega;

    @Column(name = "documento", length = 10, nullable = false)
    private String documento;

    @Column(name = "nro_docum", length = 10, nullable = false)
    private Integer nroDocum;

    @Column(name = "id_calculo", nullable = false)
    private Integer idCalculo;

    @Column(name = "fecha_movimiento", nullable = false)
    private LocalDate fechaMovimiento;

    @Column(name = "id_estado", nullable = false)
    private Integer idEstado;

    // Relación Many-to-One con M_MotivoAjuste (FK)
    @ManyToOne
    @JoinColumn(name = "id_motivo", nullable = false)
    private MotivoAjusteStock motivoAjuste;

    @Column(name = "observacion", length = 250, nullable = false)
    private String observacion;

    @Column(name = "vista", length = 16, nullable = false)
    private String vista;

    @Column(name = "fecha_mod", nullable = false)
    private LocalDateTime fechaMod;

    @Type(JsonType.class)
    @Column(name = "logs", columnDefinition = "jsonb")
    private List<Auditoria> logs;

    // Relación One-to-Many con Td_AjusteStock (Detalle)
    // Mapeado por el campo 'cabecera' en Td_AjusteStock
    @OneToMany(mappedBy = "cabecera", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<AjusteStockDetalle> detalles;

}

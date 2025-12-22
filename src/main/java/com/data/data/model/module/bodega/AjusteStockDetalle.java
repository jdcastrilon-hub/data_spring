package com.data.data.model.module.bodega;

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
@Table(name = "td_ajustestock")
@Data
@NoArgsConstructor
@Getter
@Setter
public class AjusteStockDetalle {

    @EmbeddedId
    private AjusteStockDetallePK id;

    // Relación Many-to-One con T_AjusteStock (Cabecera)
    // El campo 'id_trans' es parte de la clave compuesta.
    @MapsId("idTrans") // Mapea el campo 'idTrans' de Td_AjusteStockId a la FK
    @ManyToOne
    @JoinColumn(name = "id_trans", referencedColumnName = "id_trans")
    @JsonIgnore
    private AjusteStock cabecera;

    // --- Resto de los campos ---

    @Column(name = "id_ubicacion", nullable = false)
    private Integer idUbicacion;

    @Column(name = "id_lote", nullable = false)
    private Integer idLote;

    @Column(name = "cant_disp", nullable = false)
    private Integer cantDisp;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

}

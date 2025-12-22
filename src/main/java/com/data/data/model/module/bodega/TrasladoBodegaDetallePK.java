package com.data.data.model.module.bodega;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
public class TrasladoBodegaDetallePK implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "id_trans")
    private Integer idTrans;

    @Column(name = "id_articulo")
    private Integer idArticulo;

    @Column(name = "linea")
    private Integer linea;

    // Archivo: TrasladoBodegaDetalle.java

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        TrasladoBodegaDetallePK that = (TrasladoBodegaDetallePK) o;
        // Deben comparar todos los campos que componen la PK
        return Objects.equals(idTrans, that.idTrans) &&
                Objects.equals(idArticulo, that.idArticulo) &&
                Objects.equals(linea, that.linea);
    }

    @Override
    public int hashCode() {
        // Deben incluir todos los campos de la PK
        return Objects.hash(idTrans, idArticulo, linea);
    }

}

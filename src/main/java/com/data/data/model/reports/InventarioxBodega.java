package com.data.data.model.reports;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class InventarioxBodega {
    private String bodega; 
    private String codArticulo; 
    private String nomArticulo;
    private String estado;
    private String unidad;
    private Integer cantidad;
}

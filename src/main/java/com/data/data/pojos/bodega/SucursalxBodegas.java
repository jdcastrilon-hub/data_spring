package com.data.data.pojos.bodega;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@Getter
@Setter
public class SucursalxBodegas {

    private Integer id;
    private Integer idEmpresa;
    private String codSucursal;
    private String nomSucursal;
    private List<BodegaPojo> list_bodegas;
}

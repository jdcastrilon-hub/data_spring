package com.data.data.pojos.bodega;

import java.util.List;
import com.data.data.model.module.bodega.Negocios;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@Getter
@Setter
/*Clase virtual que traera informacion para reportes
 * Empresa / negocios  /Sucursales / Bodegas
 */
public class EmpresaxNegocioxSucursalesxBodegas {

    private Integer idEmpresa;
    private String NombreEmpresa;
    private List<SucursalxBodegas> Sucursales;
    private List<Negocios> Negocios;

}

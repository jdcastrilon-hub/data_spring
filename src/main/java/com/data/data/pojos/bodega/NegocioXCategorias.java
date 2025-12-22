package com.data.data.pojos.bodega;

import java.util.List;

import com.data.data.model.module.bodega.Categorias;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@Getter
@Setter
public class NegocioXCategorias {
    private Integer idEmpresa;
    private Integer idNegocio;
    private String negocio;
    private String nombreNegocio;
    private List<Categorias> ListCategorias;
}

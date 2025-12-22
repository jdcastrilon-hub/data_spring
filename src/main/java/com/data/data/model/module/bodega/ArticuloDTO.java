package com.data.data.model.module.bodega;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ArticuloDTO {
    
    private int id; 
    private Categorias objCategoria;
    private SubCategorias subCategoria;
    
   

}

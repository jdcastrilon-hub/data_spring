package com.data.data.pojos.bodega;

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
public class BodegaPojo {

    private Integer id;
    private String codBodega;
    private String nomBodega;

}

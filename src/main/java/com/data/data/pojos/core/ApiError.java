package com.data.data.pojos.core;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiError implements Serializable {

    private String code;
    private String field;
    private String message;


}

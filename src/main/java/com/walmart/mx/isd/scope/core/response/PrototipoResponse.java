package com.walmart.mx.isd.scope.core.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrototipoResponse {

    private long idPrototipo;
    private long idFormato;
    private String descFormato;
    private String descPrototipo;
    private Integer estatus;
}

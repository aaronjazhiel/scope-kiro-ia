package com.walmart.mx.isd.scope.core.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormatoNegocioResponse {
    private Integer idNegocio;
    private  String descNegocio;
    private Integer idFormato;
    private  String descFormato;
    private  Integer estatus;

}

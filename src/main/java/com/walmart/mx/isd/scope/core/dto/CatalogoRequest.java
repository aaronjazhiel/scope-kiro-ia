package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CatalogoRequest {
    private Integer id;
    @NotEmpty
    private String nombre;
    private  Integer idNegocio; //valor ocupado para el  flujo de mergeNecio
    private Integer idFormato;
}

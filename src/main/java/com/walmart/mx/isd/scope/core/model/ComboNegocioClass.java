package com.walmart.mx.isd.scope.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComboNegocioClass {
    private Integer idformatoNegocio;
    private Integer estatus;
    private String descFormato;
}
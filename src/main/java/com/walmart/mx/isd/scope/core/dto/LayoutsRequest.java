package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class LayoutsRequest {
    private Long idFormato;
    private Long estado;
    private Long idLayouts;
    private Boolean probadoresCatalogo;
    private Boolean consultaApradores;
}

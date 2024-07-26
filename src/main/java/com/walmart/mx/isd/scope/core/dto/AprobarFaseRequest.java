package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AprobarFaseRequest {
    private Integer idLayouts;
    private TipoAprobacion tipo;
    private String comentarios;
    private Integer idEstatus;
    private String grupo;
}
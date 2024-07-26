package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AprobarFaseRequest {
    @NotNull
    private Integer idLayouts;
    @NotNull
    private TipoAprobacion tipo;
    @NotEmpty
    private String comentarios;
    @NotNull
    private Integer idEstatus;
    @NotEmpty
    private String grupo;
}
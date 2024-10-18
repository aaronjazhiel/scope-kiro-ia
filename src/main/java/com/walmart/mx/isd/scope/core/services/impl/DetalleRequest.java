package com.walmart.mx.isd.scope.core.services.impl;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleRequest {
    private Integer idCombo;
    @NotNull
    private Integer cantidad;
}

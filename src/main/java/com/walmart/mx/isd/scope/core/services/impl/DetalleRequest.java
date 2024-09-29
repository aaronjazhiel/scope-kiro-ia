package com.walmart.mx.isd.scope.core.services.impl;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleRequest {
    private Integer idCombo;
    private Integer cantidad;
}

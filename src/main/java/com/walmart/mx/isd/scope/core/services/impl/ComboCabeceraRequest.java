package com.walmart.mx.isd.scope.core.services.impl;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboCabeceraRequest {
    private Integer idLayout;
    private List<DetalleRequest> detalleRequestList;
}

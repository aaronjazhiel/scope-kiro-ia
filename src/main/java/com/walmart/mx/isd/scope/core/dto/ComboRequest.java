package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboRequest {
    private  Integer idCombo;
    private  String nombreCombo;
    private  Integer idFormatoNegocio;
    private  Integer estatus;
}

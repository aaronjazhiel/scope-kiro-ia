package com.walmart.mx.isd.scope.core.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class ComboEquipoRequest {
    private  Integer idComboEquipo;
    private  Integer idCombo;
    private  Integer idEquipo;
}

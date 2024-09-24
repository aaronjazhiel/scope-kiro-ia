package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboRequest {
    private  Integer idCombo;
    private  String nombreCombo;
    private  String idFormatoNegocio;
    private  Integer estatus;
    private List<Equipos> equipos;
}

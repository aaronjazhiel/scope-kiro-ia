package com.walmart.mx.isd.scope.core.model;

import com.walmart.mx.isd.scope.core.response.EquipoResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboMaestroEquipoDetalle {
    private Integer idCombo;
    private String nombreCombo;
    private String responsable;
    private Integer totalEquipos;
    private List<EquipoResponse> equipoDetalle;
}
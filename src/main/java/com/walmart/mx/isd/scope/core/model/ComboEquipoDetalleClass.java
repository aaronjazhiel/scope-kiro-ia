package com.walmart.mx.isd.scope.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboEquipoDetalleClass {
    private Integer idCombo;
    private String nombreCombo;
    private String responsable;
    private Integer totalEquipos;
    private List<EquipoDetalle> equipoDetalle;

}

package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboLayoutsCabeceraDto {
    private Integer idCombo;
    private Long idLayouts;
    private String nombreCombo;
    private String responsable;
    private Integer cantidad;
    private Integer totalEquipos;
    private List<ComboLayoutsDetalleDto> comboLayoutsDetalleDtos;
}

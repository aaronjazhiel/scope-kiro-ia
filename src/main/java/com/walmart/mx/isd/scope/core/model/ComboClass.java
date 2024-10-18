package com.walmart.mx.isd.scope.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComboClass {
    private Integer idCombo;
    private String nombreCombo;
    private Integer estatus;
    private Integer cantidad;
    List<ComboNegocioClass> comboNegocioClassList;
}
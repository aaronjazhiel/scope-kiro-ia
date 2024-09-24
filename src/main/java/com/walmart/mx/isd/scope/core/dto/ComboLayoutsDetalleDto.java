package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComboLayoutsDetalleDto {
    private  Integer idLayouts;
    private  Integer idCatalogo;
    private  Integer cantidadDispositivos;
    private  Integer estatus;
    private  Integer idOrderCombo;
}

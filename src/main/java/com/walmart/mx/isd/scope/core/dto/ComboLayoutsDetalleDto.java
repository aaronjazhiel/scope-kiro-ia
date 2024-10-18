package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComboLayoutsDetalleDto {
    private Integer idCatalogo;
    private Integer cantidadDispositivo;
    private Integer estatus;
    private Integer idOrderCombo;
    private Integer idOrden;
    private String tipo;
    private String equipo;
    private String ubicacion;
    private String imagenConfiguracion;
    private String responsableIt;
    private String modeloNumeroParte;
    private Integer idPrototipo;
}
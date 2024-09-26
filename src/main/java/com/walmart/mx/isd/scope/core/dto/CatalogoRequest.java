package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CatalogoRequest {
    private Integer id;
    private String nombre;
    private  Integer idNegocio; //valor ocupado para el  flujo de mergeNecio
    private Integer idFormato;
    private  Integer idCatalogo;
    private  String descFormato;

    private  String descNegocio;
    private Integer idPrototipo;
    private Integer idTipo;
    private String equipo;
    private String ubicacion;
    private String imagenConfiguracion;
    private String opcion;
    private String modeloNumeroParte;
    private String responsableIt;
    private String proveedor;
    private String descripcion;
    private Integer cantidadDispositivo;
    private String descPrototipo;
}

package com.walmart.mx.isd.scope.core.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipoDetalle {

    private Integer idCatalogo;
    private String equipo;
    private String ubicacion;
    private String imagenConfiguracion;
    private String modelo;
    private String proveedor;
    private String responsable;
    private Integer cantidad;
    private Integer idCombo;
    private Integer idComboEquipo;
    private Integer idPrototipo;
    private  Integer estatus;

    
}



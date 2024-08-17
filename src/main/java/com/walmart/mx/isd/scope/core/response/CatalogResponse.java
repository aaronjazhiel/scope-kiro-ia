package com.walmart.mx.isd.scope.core.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CatalogResponse {
    public Long idCatalogo;
    public Long idPrototipo;
    public String descPrototipo;
    public   String equipo;
    public String tipo;
    public String ubicacion;
    public String imagenConfiguracion;
    public String opcion;
    public String modeloNumeroParte;
    public String responsableIt;
    public String proveedor;
    public  String descripcion;
    public Long cantidadDispositivo;
    public Date ultimaModificacion;
    public Long idTipo;
    public Integer estatus;
}




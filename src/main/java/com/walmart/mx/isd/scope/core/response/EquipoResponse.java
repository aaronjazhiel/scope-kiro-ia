package com.walmart.mx.isd.scope.core.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipoResponse {
    public Integer idCatalogo;
    public Integer idPrototipo;
    public String descPrototipo;
    public String equipo;
    public String tipo;
    public String ubicacion;
    public String imagenConfiguracion;
    public String opcion;
    public String modeloNumeroParte;
    public String responsableIt;
    public String proveedor;
    public String descripcion;
    public Integer cantidadDispositivo;
    public Date ultimaModificacion;
    public Integer idTipo;
    public Integer estatus;
}
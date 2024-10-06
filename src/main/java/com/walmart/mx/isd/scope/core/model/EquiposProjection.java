package com.walmart.mx.isd.scope.core.model;

import java.util.Date;

public interface EquiposProjection {
	Long getIdCatalogo();
	Long getIdPrototipo();
	String getEquipo();
	String getTipo();
	String getUbicacion();
	String getModeloNumeroParte();
	String getResponsableIt();
	String getProveedor();
	String getDescripcion();
	Long getCantidadDispositivo();
	Date getUltimaModificacion();
	Long getIdTipo();
}
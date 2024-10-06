package com.walmart.mx.isd.scope.core.model;

import java.util.Date;

public interface EquiposProjection {
	Long getIdCatalogo();
	Long getIdPrototipo();
	String getDescPrototipo();
	String getEquipo();
	Long getIdTipo();
	String getTipo();
	String getUbicacion();
	String getModeloNumeroParte();
	String getResponsableIt();
	String getProveedor();
	String getDescripcion();
	Long getCantidadDispositivo();
	Date getUltimaModificacion();
	String getImagenConfiguracion();
	String getOpcion();
	Integer getEstatus();
}
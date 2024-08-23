package com.walmart.mx.isd.scope.core.model;

public interface SolicitudProjection {
	Integer getIdLayouts();
	Integer getIdPrototipo();
	String getLayoutCad();
	String getLayoutPdf();
	String getFechaCarga();
	Integer getIdEstatus();
	String getDescEstatus();
	String getUltimaModificacion();
	String getComentarios();
	String getFlujoAprobacion();
	String getEstadoAprobacion();
	String getRechazo();
	String getTipoSolicitud();
	Integer getIdFormato();
	String getDescFormato();
	String getTotalEquipos();
	String getUserPropietario();

}
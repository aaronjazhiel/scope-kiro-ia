package com.walmart.mx.isd.scope.core.dto;

import java.util.Date;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

import lombok.Data;

public @Data class LayoutDTO {
	
	private Integer idLayouts;
	private Integer idPrototipo;
	private String layoutCad;
	private String layoutPdf;
	private Date fechaCarga;
	private EstatusModel idEstatus;
	private Date UltimaModificacion;
	private String comentarios;


}

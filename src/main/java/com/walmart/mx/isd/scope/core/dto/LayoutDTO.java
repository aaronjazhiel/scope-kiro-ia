package com.walmart.mx.isd.scope.core.dto;

import java.util.Date;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

import lombok.Data;
//Dto encargado de transportar los datos de la tabla LayoutDTO
public @Data class LayoutDTO {
// codigo encargado de inprimir la informacion de los layouts al momento de carga
	private Integer idLayouts;
	private Integer idPrototipo;
	private String layoutCad;
	private String layoutPdf;
	private Date fechaCarga;
	private EstatusModel idEstatus;
	private Date UltimaModificacion;
	private String comentarios;


}

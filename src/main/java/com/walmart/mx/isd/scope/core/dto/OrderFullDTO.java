package com.walmart.mx.isd.scope.core.dto;

import java.util.List;

import lombok.Data;
//DTO que se encarga de mosntrar los layouts totales aprobados, rechazados y faltantes.
public @Data class OrderFullDTO {
	
	private Long idLayout;
	private List<String> aprobados;
	private List<String> faltaAprobacion;
	private List<String> rechazos;
	public List<HistorialComentariosDTO> historialComentariosDTOs;
	public List<CatalogosDTO> catalogosDTOs;

}

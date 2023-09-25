package com.walmart.mx.isd.scope.core.dto;
//Dto encargado de transportar los datos de la tabla OrderCatalogosDTO
import lombok.Data;

public @Data class OrderCatalogDTO {
// Codigo que se encarga de traer el id del layout y al grupo que pertenece la solicitud			
	private Long idLayout;
	private String grupo;
	
}

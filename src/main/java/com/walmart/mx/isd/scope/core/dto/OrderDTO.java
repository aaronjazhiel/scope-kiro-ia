package com.walmart.mx.isd.scope.core.dto;


import lombok.Data;
//Dto encargado de transportar los datos de la tabla OrderDTO
public @Data class OrderDTO {
//codigo que se encarga de traer la orden solicitada 
		private Long idLayout;
		private Long idEstatus;
		private String comentario;
		private String usuario;
		private String grupo;
}

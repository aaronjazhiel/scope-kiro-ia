package com.walmart.mx.isd.scope.core.dto;

import java.util.ArrayList;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//DTO encargado de octener el flujo de aprobacion de un layout
@AllArgsConstructor
@NoArgsConstructor
public @Data class OrdersLayoutsDTO {
	
	private String flujoAprobacion;
	private ArrayList<Order> orders;

}

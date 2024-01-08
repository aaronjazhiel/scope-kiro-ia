package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Dto encargado de transportar los datos de la tabla Order
@AllArgsConstructor
@NoArgsConstructor
public @Data class Order {
//Codigo en se encarga de mandar la cantidad de dispositivos solicitados al momento de hacer la peticion
    private Long idLayouts;
    private Long idCatalogo;
    private String cantidadDispositivos;
	
}

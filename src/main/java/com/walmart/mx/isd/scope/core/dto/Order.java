package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
public @Data class Order {
	
    private Long idLayouts;
    private Long idCatalogo;
    private String cantidadDispositivos;
	
}

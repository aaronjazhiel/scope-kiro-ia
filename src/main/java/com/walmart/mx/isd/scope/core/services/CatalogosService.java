package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.dto.OrdersLayoutsDTO;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.response.GenericResponse;

// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla catalogos
public interface CatalogosService {
	
	public List<ScCatalogosModel> guardarCatalogo(List<ScCatalogosModel> scCatalogosModels);
	public ScCatalogosModel guardarCatalogo(ScCatalogosModel scCatalogosModels);
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo,Integer estatus);
	public List<ScCatalogosModel> findOrderCatalogs(Long idLayout);
	public List<ScCatalogosModel> findOrderCatalogsPlataformas(Long idLayout);
	public List<ScCatalogosModel> findOrderCatalogsGuiasMecanicas(Long idLayout);
	public List<ScCatalogosModel> findOrderCatalogsTelecomunicaciones(Long idLayout);
	GenericResponse<Boolean> saveOrderCatalogs(OrdersLayoutsDTO ordersLayoutsDTO);
}

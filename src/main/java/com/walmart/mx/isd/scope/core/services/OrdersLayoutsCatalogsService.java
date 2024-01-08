package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Orders Layouts
public interface OrdersLayoutsCatalogsService {
	
	public List<OrdersLayoutsCatalogsModel> guardarOrden(List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModels);
	public List<OrdersLayoutsCatalogsModel> findById(Long idLayout);
	public List<OrdersLayoutsCatalogsModel> updateOrder(List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModel);

}

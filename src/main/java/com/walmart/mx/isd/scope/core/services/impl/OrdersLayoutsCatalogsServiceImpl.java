package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsCatalogsRepository;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;

@Service
public class OrdersLayoutsCatalogsServiceImpl implements OrdersLayoutsCatalogsService{
// Autowired que inyecta las dependecias de la clase ordersLayoutsCatalogsRepository	
	@Autowired
	OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;
//peticion que guarda la orden de los layauts 
	@Transactional
	@Override
	public List<OrdersLayoutsCatalogsModel> guardarOrden(List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModels) {
		return ordersLayoutsCatalogsRepository.saveAll(ordersLayoutsCatalogsModels);
	}
//Peticion que trae una lista de las orders de los layauts por medio de su id
	@Override
	public List<OrdersLayoutsCatalogsModel> findById(Long idLayout) {
		return ordersLayoutsCatalogsRepository.findByIdLayouts(idLayout);
	}
//peticion que actualiza la order de loyouts 	
	@Transactional
	@Override
	public List<OrdersLayoutsCatalogsModel> updateOrder(List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModel) {
		return ordersLayoutsCatalogsRepository.saveAll(ordersLayoutsCatalogsModel);
	}


}

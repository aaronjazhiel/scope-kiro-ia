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
	
	@Autowired
	OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;
	
	@Transactional
	@Override
	public List<OrdersLayoutsCatalogsModel> guardarOrden(List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModels) {
		return ordersLayoutsCatalogsRepository.saveAll(ordersLayoutsCatalogsModels);
	}

	@Override
	public List<OrdersLayoutsCatalogsModel> findById(Long idLayout) {
		return ordersLayoutsCatalogsRepository.findByIdLayouts(idLayout);
	}
	
	@Transactional
	@Override
	public List<OrdersLayoutsCatalogsModel> updateOrder(List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModel) {
		return ordersLayoutsCatalogsRepository.saveAll(ordersLayoutsCatalogsModel);
	}


}

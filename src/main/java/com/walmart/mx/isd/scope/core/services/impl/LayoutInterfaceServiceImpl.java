package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;

@Service
public class LayoutInterfaceServiceImpl implements LayoutInterfaceService {

	@Autowired
	JpaLayoutRepository jpaLayoutRepository;
	
	@Override
	@Transactional
	public void guardarLayouts(LayoutsModel layouts) {
		jpaLayoutRepository.save(layouts);
		
	}

	@Override
	public List<LayoutsModel> obtenerLayouts(long idFormato) {
		return jpaLayoutRepository.fetchLayoutEstatusDataInnerJoin(idFormato);
	}

	@Override
	public LayoutsModel getLayout(Integer idLayout) {
		return jpaLayoutRepository.findByIdLayout(idLayout);
	}

	@Override
	public LayoutsModel updateLayout(LayoutsModel layoutsModel) {
		return jpaLayoutRepository.save(layoutsModel);
	}

}

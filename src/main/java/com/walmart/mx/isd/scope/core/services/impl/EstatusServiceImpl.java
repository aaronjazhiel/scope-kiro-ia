package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.repositories.EstatusRepository;
import com.walmart.mx.isd.scope.core.services.EstatusService;

@Service
public class EstatusServiceImpl implements EstatusService{
	
	@Autowired
	EstatusRepository estatusRepository;

	@Override
	public Optional<EstatusModel> findByIdEstatus(Integer idEstatus) {
		return estatusRepository.findById(idEstatus);
	}

	@Override
	public List<EstatusModel> findByIdEstatusAprobadores(List<Long> idList) {
		return estatusRepository.findByIdEstatusAprobadores(idList);
	}

	@Override
	public List<String> findByIdEstadoForOrder(List<Long> list) {
		return estatusRepository.findByIdEstadoForOrder(list);
	}

}

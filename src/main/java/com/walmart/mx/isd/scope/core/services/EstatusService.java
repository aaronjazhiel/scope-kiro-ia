package com.walmart.mx.isd.scope.core.services;

import java.util.List;
import java.util.Optional;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

public interface EstatusService {
	public Optional<EstatusModel> findByIdEstatus(Long idEstatus);
	public List<EstatusModel> findByIdEstatusAprobadores(List<Long> list);
	public List<String> findByIdEstadoForOrder(List<Long> list);
}

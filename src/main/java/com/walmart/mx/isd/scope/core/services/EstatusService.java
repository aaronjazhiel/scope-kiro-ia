package com.walmart.mx.isd.scope.core.services;

import java.util.Optional;

import com.walmart.mx.isd.scope.core.model.EstatusModel;

public interface EstatusService {
	public Optional<EstatusModel> findByIdEstatus(Long idEstatus);
}

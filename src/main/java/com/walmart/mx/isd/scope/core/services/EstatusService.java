package com.walmart.mx.isd.scope.core.services;

import java.util.List;
import java.util.Optional;

import com.walmart.mx.isd.scope.core.model.EstatusModel;
// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Estatus
public interface EstatusService {
	public Optional<EstatusModel> findByIdEstatus(Integer idEstatus);
	public List<EstatusModel> findByIdEstatusAprobadores(List<Long> list);
	public List<String> findByIdEstadoForOrder(List<Long> list);
}

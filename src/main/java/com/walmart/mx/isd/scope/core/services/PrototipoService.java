package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;

public interface PrototipoService {

	public List<PrototipoModelo> getPrototipos(long idFormato);
		
}

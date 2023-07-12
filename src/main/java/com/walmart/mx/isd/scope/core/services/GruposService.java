package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;



public interface GruposService {
	
	public List<GruposNegociosFormatosModel> findByDesc(List<String> groups);

}

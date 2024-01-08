package com.walmart.mx.isd.scope.core.services;

import java.util.List;


import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Grupos
public interface GruposService {
	
	public List<GruposNegociosFormatosModel> findByDesc(List<String> groups);

}

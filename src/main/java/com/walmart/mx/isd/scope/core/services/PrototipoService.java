package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;

public interface PrototipoService {

	public List<PrototipoModelo> getPrototipos(long idFormato);
	public PrototipoModelo getJson(String prototipo, List<MultipartFile> descripcion);
	
	
	
	
		
}

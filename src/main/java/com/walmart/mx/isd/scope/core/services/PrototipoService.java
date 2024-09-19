package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Prototipo
public interface PrototipoService {
	public List<PrototipoModelo> getPrototipos(Long idFormato);
	public List<PrototipoModelo> getPrototipos(String idFormato);
}

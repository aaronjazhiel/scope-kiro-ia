package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.services.PrototipoService;

@Service
public class PrototipoServiceImpl implements PrototipoService { 

	@Autowired
	PrototipoRepository prototipoRepository;

	@Override
	public List<PrototipoModelo> getPrototipos(long idFormato) {
		return prototipoRepository.findByIdFormato(idFormato);
	}

	@Override
	public PrototipoModelo getJson(String prototipo, List<MultipartFile> descripcion) {
		PrototipoModelo prototipoJson = new PrototipoModelo();
		return prototipoJson;
	}
	
}

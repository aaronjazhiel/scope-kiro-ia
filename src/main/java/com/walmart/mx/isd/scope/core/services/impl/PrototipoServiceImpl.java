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
// Autowired que inyecta las dependecias de la clase prototipoRepository	
	@Autowired
	PrototipoRepository prototipoRepository;
//peticion que trae una lista de los prototipos por medio de su id de formato
@Override
	public List<PrototipoModelo> getPrototipos(Long idFormato) {
		List<PrototipoModelo> response;
		if(idFormato!=null){
			 response = prototipoRepository.findByIdFormato(idFormato);
		}else {
			 response = prototipoRepository.findAll();
		}
		return response;
	}

}

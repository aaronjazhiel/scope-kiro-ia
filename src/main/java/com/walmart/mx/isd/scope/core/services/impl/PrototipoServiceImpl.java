package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.services.PrototipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
			response = prototipoRepository.findByIdFormatoAndEstatus(idFormato,1);
		}else {
			response = prototipoRepository.findAllByEstatus(1);
		}
		return response;
	}

}

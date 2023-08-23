package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
import com.walmart.mx.isd.scope.core.repositories.GruposRepository;
import com.walmart.mx.isd.scope.core.services.GruposService;

@Service
public class GruposServiceImpl implements GruposService{
	
	@Autowired
	GruposRepository gruposRepository;

	@Override
	public List<GruposNegociosFormatosModel> findByDesc(List<String> groups) {
		return gruposRepository.findByDescGrupo(groups);
	}

}

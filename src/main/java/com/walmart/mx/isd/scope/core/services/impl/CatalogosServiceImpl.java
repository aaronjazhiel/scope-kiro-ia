package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.repositories.CatalogosRepository;
import com.walmart.mx.isd.scope.core.services.CatalogosService;

@Service
public class CatalogosServiceImpl implements CatalogosService{
	
	@Autowired
	CatalogosRepository catalogosRepository;
	
	@Transactional
	@Override
	public List<ScCatalogosModel> guardarCatalogo(List<ScCatalogosModel> scCatalogosModels) {
		return catalogosRepository.saveAll(scCatalogosModels);
		
	}

	@Override
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo) {
		return catalogosRepository.findByIdPrototipo(idPrototipo);
	}
	
	@Transactional
	@Override
	public ScCatalogosModel guardarCatalogo(ScCatalogosModel scCatalogosModels) {
		return catalogosRepository.save(scCatalogosModels);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogs(Long idLayout) {
		return catalogosRepository.findOrderCatalogs(idLayout);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogsPlataformas(Long idLayout) {
		return catalogosRepository.findOrderCatalogsPlataformas(idLayout);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogsGuiasMecanicas(Long idLayout) {
		return catalogosRepository.findOrderCatalogsGuiasMecanicas(idLayout);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogsTelecomunicaciones(Long idLayout) {
		return catalogosRepository.findOrderCatalogsTelecomunaciones(idLayout);
	}
	
}

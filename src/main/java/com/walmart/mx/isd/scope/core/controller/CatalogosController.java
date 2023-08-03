package com.walmart.mx.isd.scope.core.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.services.CatalogosService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
public class CatalogosController {
	
	@Autowired
	CatalogosService catalogosService;
	
	@GetMapping(path = "/obtener/catalogo/{idPrototipo}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<ScCatalogosModel>> getCatalogo(@PathVariable("idPrototipo") long idPrototipo) {
		log.info("MS para buscar el catalogo correspondientes al idPrototipo: "+idPrototipo);
		return ResponseEntity.ok().body(catalogosService.findByIdPrototipo(idPrototipo));
	}
	

}

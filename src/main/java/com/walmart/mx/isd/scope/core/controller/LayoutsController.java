package com.walmart.mx.isd.scope.core.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
public class LayoutsController {
	
	@Autowired
	LayoutInterfaceService layoutInterfaceService;
	
	
//	@GetMapping(path = "/obtener/layouts/{idFormato}", produces = MediaType.APPLICATION_JSON_VALUE)
//	public  ResponseEntity<List<LayoutsModelDTO>> prototipos(@PathVariable("idFormato") long idFormato) {
//		log.info("MS para buscar layouts correspondiontes al id de formato: "+idFormato);
//		return ResponseEntity.ok().body(layoutInterfaceService.obtenerLayouts(idFormato));
//	}

}

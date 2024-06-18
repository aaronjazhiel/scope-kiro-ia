package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@Slf4j
public class GenericController {
	@Autowired
	GenericoService genericoService;

	@GetMapping(path = "/obtener/tipos", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<Tipos>> prototipos(){

		List<Tipos> responseService = genericoService.getTipos();
		return ResponseEntity.ok().body(responseService);
	}
}

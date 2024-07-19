package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Slf4j
public class GenericController {
	@Autowired
	GenericoService genericoService;

	@GetMapping(path = "/obtener/tipos", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<Page<ViewTipoPrototipoModel>> prototipos(@RequestParam(name = "idPrototipo", required = true)Integer idPrototipo, @ParameterObject PageParams pageParams) {
		log.info("request prototipos : {}",pageParams);
		Page<ViewTipoPrototipoModel> responseService = genericoService.getTipos(idPrototipo,pageParams);
		log.info("response prototipos : {}",responseService);
		return ResponseEntity.ok().body(responseService);
	}
}

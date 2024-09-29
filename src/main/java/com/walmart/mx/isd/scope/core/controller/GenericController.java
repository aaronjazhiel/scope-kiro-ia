package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.ScopeResponse;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api")
@Slf4j
public class GenericController {
	@Autowired
	GenericoService genericoService;
	@Autowired
	Utileria utileria;

	@GetMapping(path = "/obtener/tipos", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<Page<ViewTipoPrototipoModel>> prototipos(@RequestParam(name = "idPrototipo", required = true)Integer idPrototipo, @ParameterObject PageParams pageParams) {
		log.info("request prototipos : {}",pageParams);
		Page<ViewTipoPrototipoModel> responseService = genericoService.getTipos(idPrototipo,pageParams);
		log.info("response prototipos : {}",responseService);
		return ResponseEntity.ok().body(responseService);
	}

	@GetMapping("/export/scope")
	public ResponseEntity<byte[]>  exportToExcel(@RequestParam(name = "idLayout", required = true)Integer idLayout) throws IOException {
		ScopeResponse excelFile =genericoService.exportScope(idLayout);
		log.info("Response exceFile:{}",excelFile.getNombre());
		// Configurar los encabezados de la respuesta
		HttpHeaders headers = new HttpHeaders();
		headers.add("Content-Disposition", "attachment; filename="+excelFile.getNombre());
		headers.add("fileName", excelFile.getNombre());
		headers.add("Content-Type", "application/vnd.ms-excel");
		// Devolver el archivo Excel
		return new ResponseEntity<>(excelFile.getFile(), headers, HttpStatus.OK);
	}

}

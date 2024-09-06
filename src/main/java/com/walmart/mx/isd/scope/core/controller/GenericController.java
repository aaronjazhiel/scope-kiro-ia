package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.response.ResponseFileAdmin;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import com.walmart.mx.isd.scope.core.services.impl.GenericoServiceImp;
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
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.apache.commons.io.IOUtils.toByteArray;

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
		byte[] excelFile =genericoService.exportScope(idLayout);

		// Configurar los encabezados de la respuesta
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
		headers.setContentDispositionFormData("attachment", "personas.xlsx");

		// Devolver el archivo Excel
		return new ResponseEntity<>(excelFile, headers, HttpStatus.OK);
	}
	@GetMapping("/export/excel")
	public ResponseEntity<byte[]> downloadExcel() throws IOException {

		ByteArrayInputStream stream = utileria.generateExcelWithScanSerif();
		byte[] bytes = toByteArray(stream);

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=archivo_con_scanserif.xlsx")
				.contentType(MediaType.APPLICATION_OCTET_STREAM)
				.body(bytes);
	}
}

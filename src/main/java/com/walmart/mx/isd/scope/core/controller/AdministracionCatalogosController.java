package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.CatalogoRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.response.CatalogResponse;
import com.walmart.mx.isd.scope.core.response.FormatoNegocioResponse;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.response.PrototipoResponse;
import com.walmart.mx.isd.scope.core.services.AdministracionCatalogoService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/administracion")
@Slf4j
public class AdministracionCatalogosController {
	@Autowired
	AdministracionCatalogoService administracionCatalogoService;



	@Operation(summary = "Registrar/Actualizar Tipo de Equipos ")
	@PostMapping("/catalogos/tipo-equipos/merge")
	public GenericResponse<Integer> mergeTipos(@Valid @RequestBody CatalogoRequest request, @RequestHeader HttpHeaders headers) {
		log.info("mergeWarehouseProductThreshold::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergeTipoEquipos(request);
		log.info("mergeWarehouseProductThreshold::RESPONSE::{}", response);
		return response;
	}


	@Operation(summary = "Consultar Listado de Tipo de Equipos")
	@GetMapping("/catalogos/tipo-equipos/list")
	public GenericResponse<Page<Tipos>> getTiposList(@ParameterObject PageParams pageParams) {
		log.info("getTiposList::REQUEST");
		GenericResponse<Page<Tipos>> response = administracionCatalogoService.getTiposList(pageParams);
		log.info("getTiposList::RESPONSE::{}", response);
		return response;
	}


	@Operation(summary = "Consultar Listado de Prototipos")
	@GetMapping("/catalogos/prototipos/list")
	public GenericResponse<Page<PrototipoResponse>> getPrototiposList(@ParameterObject PageParams pageParams) {
		log.info("getPrototiposList::REQUEST");
		GenericResponse<Page<PrototipoResponse>> response = administracionCatalogoService.getPrototipoList(pageParams);
		log.info("getPrototiposList::RESPONSE::{}", response);
		return response;
	}

	@Operation(summary = "Consultar Listado de Negocios")
	@GetMapping("/catalogos/negocios/list")
	public GenericResponse<Page<NegocioModel>> getNegociosList(@ParameterObject PageParams pageParams) {
		log.info("gesNegociosList::REQUEST");
		GenericResponse<Page<NegocioModel>> response = administracionCatalogoService.getNegocioList(pageParams);
		log.info("gesNegociosList::RESPONSE::{}", response);
		return response;
	}


	@Operation(summary = "Consultar Listado de catalogos")
	@GetMapping("/catalogos/catalogo/list")
	public GenericResponse<Page<CatalogResponse>> getCatalogoList(@ParameterObject PageParams pageParams) {
		log.info("getCatalogosList::REQUEST");
		GenericResponse<Page<CatalogResponse>> response = administracionCatalogoService.getCatalogosList(pageParams);
		log.info("getCatalogosList::RESPONSE::{}", response);
		return response;
	}


	@Operation(summary = "Consultar Listado de catalogo administracion")
	@GetMapping("/catalogos/list")
	public GenericResponse<List<String>> getCatalogoAdminList() {
		log.info("getCatalogoAdminList::REQUEST");
		GenericResponse<List<String>> response = administracionCatalogoService.getCatalogosAdminList();
		log.info("getCatalogoAdminList::RESPONSE::{}", response);
		return response;
	}

	@Operation(summary = "Consultar Listado de formatos de negocio")
	@GetMapping("/catalogos/formato-negocio/list")
	public GenericResponse<Page<FormatoNegocioResponse>> getFormatoNegociosList(@ParameterObject PageParams pageParams) {
		log.info("getFormatoNegociosList::REQUEST");
		GenericResponse<Page<FormatoNegocioResponse>> response = administracionCatalogoService.getFormatoNegociosList(pageParams);
		log.info("getFormatoNegociosList::RESPONSE::{}", response);
		return response;
	}
}

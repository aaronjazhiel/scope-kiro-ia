package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.AdministradorCatalogoEnum;
import com.walmart.mx.isd.scope.core.dto.CatalogoRequest;
import com.walmart.mx.isd.scope.core.dto.ComboEquipoRequest;
import com.walmart.mx.isd.scope.core.dto.ComboRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.ComboClass;
import com.walmart.mx.isd.scope.core.model.ComboEquipoDetalleClass;
import com.walmart.mx.isd.scope.core.model.ComboEquipoProjection;
import com.walmart.mx.isd.scope.core.model.ComboModel;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.response.CatalogResponse;
import com.walmart.mx.isd.scope.core.response.FormatoNegocioResponse;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.response.PrototipoResponse;
import com.walmart.mx.isd.scope.core.response.ResponseFileAdmin;
import com.walmart.mx.isd.scope.core.services.AdministracionCatalogoService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/administracion")
@Slf4j
public class AdministracionCatalogosController {
	@Autowired
	AdministracionCatalogoService administracionCatalogoService;



	@Operation(summary = "Registrar/Actualizar Tipo de Equipos ")
	@PostMapping("/catalogos/tipo-equipo/merge")
	public GenericResponse<Integer> mergeTipos(@Valid @RequestBody CatalogoRequest request) {
		log.info("mergeTipos::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergeTipoEquipos(request);
		log.info("mergeTipos::RESPONSE::{}", response);
		return response;
	}

	@Operation(summary = "Registrar/Actualizar Tipo de prototipos ")
	@PostMapping("/catalogos/prototipo/merge")
	public GenericResponse<Integer> mergePrototipos(@Valid @RequestBody CatalogoRequest request) {
		log.info("mergePrototipos::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergePrototipos(request);
		log.info("mergePrototipos::RESPONSE::{}", response);
		return response;
	}

	@Operation(summary = "Registrar/Actualizar Tipo de negocios ")
	@PostMapping("/catalogos/negocio/merge")
	public GenericResponse<Integer> mergenegocios(@Valid @RequestBody CatalogoRequest request) {
		log.info("mergenegocios::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergenegocios(request);
		log.info("mergenegocios::RESPONSE::{}", response);
		return response;
	}

	@Operation(summary = "Registrar/Actualizar catalogo ")
	@PostMapping("/catalogos/catalogo/merge")
	public GenericResponse<Integer> mergeCatalogos(@Valid @RequestBody CatalogoRequest request) {
		log.info("mergeCatalogos::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergeCatalogos(request);
		log.info("mergeCatalogos::RESPONSE::{}", response);
		return response;
	}


	@Operation(summary = "Registrar/Actualizar Tipo de negocios ")
	@PostMapping("/catalogos/formato-negocio/merge")
	public GenericResponse<Integer> mergeFormatoNegocios(@Valid @RequestBody CatalogoRequest request) {
		log.info("mergeFormatoNegocios::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergeFormatoNegocios(request);
		log.info("mergeFormatoNegocios::RESPONSE::{}", response);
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


	@PutMapping("/catalogos/tipo-equipo/estatus")
	public GenericResponse<Boolean> actualizarEstadoTipoEquipo(@RequestParam Long id) {
		log.info("actualizarEstadoTipoEquipo::REQUEST",id);
		GenericResponse<Boolean> response = administracionCatalogoService.updateStatusTipoEquipo(id);
		log.info("actualizarEstadoTipoEquipo::Response",response);
		return  response;
	}
	@PutMapping("/catalogos/prototipo/estatus")
	public GenericResponse<Boolean> actualizarEstatusPrototipos(@RequestParam Long idPrototipo) {
		log.info("actualizarEstatusPrototipos::REQUEST",idPrototipo);
		GenericResponse<Boolean> response = administracionCatalogoService.updateStatusPrototipos(idPrototipo);
		log.info("actualizarEstatusPrototipos::Response",response);
		return  response;
	}
	@PutMapping("/catalogos/negocio/estatus")
	public GenericResponse<Boolean> actualizaEstatusNegocios(@RequestParam Long idNegocio) {
		log.info("actualizaEstatusNegocios::REQUEST",idNegocio);
		GenericResponse<Boolean> response = administracionCatalogoService.updateStatusNegocios(idNegocio);
		log.info("actualizaEstatusNegocios::Response",response);
		return  response;
	}
	@PutMapping("/catalogos/formato-negocio/estatus")
	public GenericResponse<Boolean> actualizarEstatusformatoNegocio(@RequestParam Long idFormato) {
		log.info("actualizarEstatusformatoNegocio::REQUEST",idFormato);
		GenericResponse<Boolean> response = administracionCatalogoService.updateStatusformatoNegocio(idFormato);
		log.info("actualizarEstatusformatoNegocio::Response",response);
		return  response;
	}
	@PutMapping("/catalogos/equipos/estatus")
	public GenericResponse<Boolean>actualzarEstatusEquipos(@RequestParam Long idCatalogo) {
		log.info("actualzarEstatusEquipos::REQUEST",idCatalogo);
		GenericResponse<Boolean> response = administracionCatalogoService.updateStatusEquipos(idCatalogo);
		log.info("actualzarEstatusEquipos::Response",response);
		return  response;
	}

	@DeleteMapping("/catalogos/delete/tipo-equipo")
	public GenericResponse<Boolean> desactivarTipoEquipo(@RequestParam Long id) {
		log.info("eliminarTipoEquipo::REQUEST",id);
		GenericResponse<Boolean> response = administracionCatalogoService.desactivarEquipo(id);
		log.info("eliminarTipoEquipo::Response",response);
		return  response;
	}
	@DeleteMapping("/catalogos/delete/prototipo")
	public GenericResponse<Boolean> desactivarPrototipos(@RequestParam Long idPrototipo) {
		log.info("desactivarPrototipos::REQUEST",idPrototipo);
		GenericResponse<Boolean> response = administracionCatalogoService.desactivarPrototipos(idPrototipo);
		log.info("desactivarPrototipos::Response",response);
		return  response;
	}
	@DeleteMapping("/catalogos/delete/negocio")
	public GenericResponse<Boolean> desactivarNegocios(@RequestParam Long idNegocio) {
		log.info("desactivarNegocios::REQUEST",idNegocio);
		GenericResponse<Boolean> response = administracionCatalogoService.desactivarNegocios(idNegocio);
		log.info("desactivarNegocios::Response",response);
		return  response;
	}
	@DeleteMapping("/catalogos/delete/formato-negocio")
	public GenericResponse<Boolean> desactivarformatoNegocio(@RequestParam Long idFormatoNegocio) {
		log.info("desactivarformatoNegocio::REQUEST",idFormatoNegocio);
		GenericResponse<Boolean> response = administracionCatalogoService.desactivarformatoNegocio(idFormatoNegocio);
		log.info("desactivarformatoNegocio::Response",response);
		return  response;
	}
	@DeleteMapping("/catalogos/delete/catalogo")
	public GenericResponse<Boolean> desactivarCatalgos(@RequestParam Long idCatalogo) {
		log.info("desactivarCatalgos::REQUEST",idCatalogo);
		GenericResponse<Boolean> response = administracionCatalogoService.desactivarCatalgos(idCatalogo);
		log.info("desactivarCatalgos::Response",response);
		return  response;
	}
	@GetMapping("/export")
	public ResponseEntity<byte[]> exportToExcel(@RequestParam AdministradorCatalogoEnum table) throws IOException {
		GenericResponse<ResponseFileAdmin> excelData = administracionCatalogoService.exportTableToExcel(table);
		HttpHeaders headers = new HttpHeaders();
		headers.add("Content-Disposition", "attachment; filename=" + excelData.getResult().getNombre() + ".xlsx");
		return new ResponseEntity<>(excelData.getResult().getFile(), headers, HttpStatus.OK);


	}

	@GetMapping("/catalogos/combo/list")
	public GenericResponse<Page<ComboClass>> getComboList(@ParameterObject PageParams pageParams) {
		log.info("getComboList::REQUEST");
		GenericResponse<Page<ComboClass>> response = administracionCatalogoService.getComboList(pageParams);
		log.info("getComboList::RESPONSE::{}", response);
		return response;
	}

	@GetMapping("/catalogos/combo-equipo/list")
	public GenericResponse<Page<ComboEquipoProjection>> getComboEquipoList(@ParameterObject PageParams pageParams) {
		log.info("getComboEquipoList::REQUEST");
		GenericResponse<Page<ComboEquipoProjection>> response = administracionCatalogoService.getComboEquipoList(pageParams);
		log.info("getComboEquipoList::RESPONSE::{}", response);
		return response;
	}

	@GetMapping("/catalogos/combo-equipo-detalle/list")
	public GenericResponse<Page<ComboEquipoDetalleClass>> getComboEquipoDetalleList(@ParameterObject PageParams pageParams) {
		log.info("getComboEquipoDetalleList::REQUEST");
		GenericResponse<Page<ComboEquipoDetalleClass>> response = administracionCatalogoService.getComboDetalleEquipoList(pageParams);
		log.info("getComboEquipoDetalleList::RESPONSE::{}", response);
		return response;
	}


	@PostMapping("/catalogos/combo/merge")
	public GenericResponse<Integer> mergeCombo(@Valid @RequestBody ComboRequest request) {
		log.info("mergeCombo::REQUEST::{}", request);
		GenericResponse<Integer> response = administracionCatalogoService.mergeCombo(request);
		log.info("mergeCombo::RESPONSE::{}", response);
		return response;
	}


/*

	@PostMapping("/catalogos/combo-equipo/merge")
	public GenericResponse<Boolean> mergeComboEquipo(@Valid @RequestBody ComboEquipoRequest request) {
		log.info("mergeCombo::REQUEST::{}", request);
		GenericResponse<Boolean> response = administracionCatalogoService.mergeComboEquipo(request);
		log.info("mergeCombo::RESPONSE::{}", response);
		return response;
	}

 */

	@PutMapping("/catalogos/combo/desactivacion")
	public GenericResponse<Boolean> desactivacionCombo(@RequestParam Integer idCombo) {
		log.info("mergeCombo::REQUEST::{}", idCombo);
		GenericResponse<Boolean> response = administracionCatalogoService.desactivacionCombo(idCombo);
		log.info("mergeCombo::RESPONSE::{}", response);
		return response;
	}

	@PutMapping("/catalogos/combo/estatus")
	public GenericResponse<Boolean> estatusCombo(@RequestParam Integer idCombo) {
		log.info("estatusCombo::REQUEST::{}", idCombo);
		GenericResponse<Boolean> response = administracionCatalogoService.estatusCombo(idCombo);
		log.info("estatusCombo::RESPONSE::{}", response);
		return response;
	}
}

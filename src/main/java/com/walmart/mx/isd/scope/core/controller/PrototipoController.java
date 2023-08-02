package com.walmart.mx.isd.scope.core.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.walmart.mx.isd.scope.core.dto.RequestLayout;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.services.CatalogosService;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.PrototipoService;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
public class PrototipoController {

	@Autowired
	PrototipoService prototipoService;
	
	@Autowired
	CatalogosService catalogosService;
	
	@Autowired
	LayoutInterfaceService layoutInterfaceService;
	
	@Autowired
	EstatusService estatusService;

	@GetMapping(path = "/obtener/prototipos/{idFormato}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<PrototipoModelo>> prototipos(@PathVariable("idFormato") long idFormato) {
		log.info("MS para buscar prototipos correspondiontes al id de formato: "+idFormato);
		return ResponseEntity.ok().body(prototipoService.getPrototipos(idFormato));
	}
	
	@GetMapping(path = "/obtener/catalogo/{idPrototipo}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<ScCatalogosModel>> getCatalogo(@PathVariable("idPrototipo") long idPrototipo) {
		log.info("MS para buscar el catalogo correspondiontes al idPrototipo: "+idPrototipo);
		return ResponseEntity.ok().body(catalogosService.findByIdPrototipo(idPrototipo));
	}
	
	@PostMapping(value = "/guardar/prototipos/descripcion", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.MULTIPART_FORM_DATA_VALUE})
	public ResponseEntity<HttpStatus> upload(RequestLayout request) {
		LayoutsModel laymodel = new LayoutsModel(); 
		laymodel.setIdPrototipo(Integer.valueOf( request.getPrototipo()));
		log.info(request.getPrototipo());
		request.getDescripcion().forEach(v -> {
			log.info(v.getOriginalFilename());
			if(v.getOriginalFilename().contains(".cad") ){
				laymodel.setLayoutCad(v.getOriginalFilename());
			} if (v.getOriginalFilename().contains(".pdf") ) {
				laymodel.setLayoutPdf(v.getOriginalFilename());
			}
			
		});
		laymodel.setIdEstatus(estatusService.findByIdEstatus(0L).get());
		laymodel.setFechaCarga(ScopeUtils.obtenerFechaActualMx());
		laymodel.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
		layoutInterfaceService.guardarLayouts(laymodel);
		log.info("Se guardo correctamente el layout.");
		return ResponseEntity.ok().body(HttpStatus.CREATED);
	}
}

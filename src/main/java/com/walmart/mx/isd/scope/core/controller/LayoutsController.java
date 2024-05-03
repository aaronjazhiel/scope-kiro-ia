package com.walmart.mx.isd.scope.core.controller;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimbusds.jose.util.StandardCharset;
import com.walmart.mx.isd.scope.core.dto.LayoutDTO;
import com.walmart.mx.isd.scope.core.dto.RequestLayout;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.utils.Constantes;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;

import lombok.extern.slf4j.Slf4j;
//Controlador de las peticiones http a la tabla catalogos
@RestController
@RequestMapping("/api")
@Slf4j
public class LayoutsController {
// Autowired que inyecta las dependecias de la clase layoutInterfaceService
	@Autowired
	LayoutInterfaceService layoutInterfaceService;
// Autowired que inyecta las dependecias de la clase estatusService
	@Autowired
	EstatusService estatusService;

	@Autowired
	private JwtUtil jwtUtil;
	
// Peticion para traer un layouts con base a su id Formato
	@GetMapping(path = "/obtener/layouts/estatus/{idFormato}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<LayoutsModel>> getLayoutsEstatus(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire,@PathVariable("idFormato") long idFormato) {
		log.info("MS para buscar layouts correspondientes al id de formato: "+idFormato);	
		try {
			byte [] expireBytes = Base64.getDecoder().decode(expire);
			String expireAt = new String (expireBytes, StandardCharset.UTF_8);
			if (!jwtUtil.validateToken(token, expireAt, user)) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error en validacion de token");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
		}
		List<LayoutsModel> layouts = layoutInterfaceService.obtenerLayouts(idFormato);
		layouts.forEach(v -> {
				v.setDescEstatus(estatusService.findByIdEstatus(v.getIdEstatus().getIdEstatus()).get().getDescEstatus());
		});
		return ResponseEntity.ok().body(layouts);
	}
// Peticion para traer un layouts con base a su id layout	
	@GetMapping(path = "/obtener/layout/{idLayout}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<LayoutsModel> getLayout(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire,@PathVariable("idLayout") Integer idLayout) {
		try {
			byte [] expireBytes = Base64.getDecoder().decode(expire);
			String expireAt = new String (expireBytes, StandardCharset.UTF_8);
			if (!jwtUtil.validateToken(token, expireAt, user)) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error en validacion de token");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
		}
		log.info("MS para mostar layout correspondientes al id de layout: "+idLayout);
		return ResponseEntity.ok().body(layoutInterfaceService.getLayout(idLayout));
	}
// Peticion para actualizar layouts correspondiente al id de formato	
	@PatchMapping(path = "/update/layout", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<HttpStatus> UpdateLayout(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire,
			@RequestBody LayoutDTO layoutDTO) {
		log.info("MS para actualizar layouts correspondientes al id de formato: "+layoutDTO.getIdLayouts());
		try {
			byte [] expireBytes = Base64.getDecoder().decode(expire);
			String expireAt = new String (expireBytes, StandardCharset.UTF_8);
			if (!jwtUtil.validateToken(token, expireAt, user)) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error en validacion de token");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
		}
		LayoutsModel layoutsModel = layoutInterfaceService.getLayout(layoutDTO.getIdLayouts());
		layoutsModel.setIdEstatus(layoutDTO.getIdEstatus());
		layoutsModel.setComentarios(layoutDTO.getComentarios());
		layoutsModel.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
		layoutInterfaceService.updateLayout(layoutsModel);
		return ResponseEntity.ok().body(HttpStatus.OK);
	}
// Peticion para guardar layouts con su informacion correspondiente
	@PostMapping(value = "/guardar/prototipos/descripcion", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE},  produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<HttpStatus> upload(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire,RequestLayout request) {
		log.info("MS para guardar layouts correspondientes: "+request);
		
		try {
			byte [] expireBytes = Base64.getDecoder().decode(expire);
			String expireAt = new String (expireBytes, StandardCharset.UTF_8);
			if (!jwtUtil.validateToken(token, expireAt, user)) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error en validacion de token");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
		}
		
		if (request.getIdLayouts() == null) {
			LayoutsModel laymodel = new LayoutsModel(); 
			laymodel.setIdPrototipo(Integer.valueOf( request.getPrototipo()));
			log.info(request.getPrototipo());
			try {// Peticion para guardar el nombre de los archivos pdf y cad dentro de la base de datos
				request.getDescripcion().forEach(prototipo -> {
					log.info(prototipo.getOriginalFilename());
					if(prototipo.getOriginalFilename().contains(".cad") ){
						laymodel.setLayoutCad(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					} if (prototipo.getOriginalFilename().contains(".pdf") ) {
						laymodel.setLayoutPdf(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					}
// peticion que guarda el Estatus, Fecha, y el comentario de layout guardado correctamente
				});
				laymodel.setIdEstatus(estatusService.findByIdEstatus(0L).get());
				laymodel.setFechaCarga(ScopeUtils.obtenerFechaActualMx());
				laymodel.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
				laymodel.setFlujoAprobacion("3,4,5,6");
				layoutInterfaceService.guardarLayouts(laymodel);
				log.info("Se guardo correctamente el layout.");
			} catch (NullPointerException e) {
				return ResponseEntity.badRequest().body(HttpStatus.BAD_REQUEST);
			}
			
		}else {
			LayoutsModel laymodel =	layoutInterfaceService.getLayout(Integer.valueOf(request.getIdLayouts().toString()));
			laymodel.setIdPrototipo(Integer.valueOf( request.getPrototipo()));
			try {
				request.getDescripcion().forEach(prototipo -> {
					log.info(prototipo.getOriginalFilename());
					if(prototipo.getOriginalFilename().contains(".cad") ){
						laymodel.setLayoutCad(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					} if (prototipo.getOriginalFilename().contains(".pdf") ) {
						laymodel.setLayoutPdf(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					}
					
				});
				laymodel.setIdEstatus(estatusService.findByIdEstatus(0L).get());
				laymodel.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
				layoutInterfaceService.guardarLayouts(laymodel);
				log.info("Se guardo correctamente el layout.");
			} catch (NullPointerException e) {
				return ResponseEntity.badRequest().body(HttpStatus.BAD_REQUEST);
			}
		}
		
		return ResponseEntity.ok().body(HttpStatus.CREATED);

		
	}
// Peticion para descargar los arvhivos selecionados	
	@GetMapping("/descargarArchivo/{nombre}")
	public ResponseEntity<ByteArrayResource> descargarReporte(@Param (value  = "token") String token,
			@Param (value  = "expire") String expire,
			@Param (value  = "user") String user,
			@PathVariable(name = "nombre") String nombre,
			HttpServletResponse response, Model model) throws IOException {
		log.info("-::Archivo a descargar: " + nombre);
		try {
			byte [] expireBytes = Base64.getDecoder().decode(expire);
			String expireAt = new String (expireBytes, StandardCharset.UTF_8);
			if (!jwtUtil.validateToken(token, expireAt, user)) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error en validacion de token");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
		}
		byte[] bytes = null;
		ByteArrayResource byteArrayResource = null;
		try {
			ByteArrayInputStream data = layoutInterfaceService.descargarFicha(nombre);
			bytes = IOUtils.toByteArray(data);
			byteArrayResource = new ByteArrayResource(bytes);
		} catch (Exception e) {
			log.error("ErrorExcepcion: ocurrio un error al descargar la ficha. " + e);
			model.addAttribute("error", true);
			model.addAttribute("message", "Ocurrio un error al intentar descargar la ficha.");

		}

		return ResponseEntity.ok().contentLength(bytes.length).header(Constantes.APPLICATION_STREAM)
				.header(Constantes.CONTENT_DISPOSITION,
						"attachment; filename=" + nombre)
				.body(byteArrayResource);

	}

}

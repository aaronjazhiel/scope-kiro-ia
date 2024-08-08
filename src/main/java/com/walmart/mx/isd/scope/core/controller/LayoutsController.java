package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.AprobarFaseRequest;
import com.walmart.mx.isd.scope.core.dto.LayoutDTO;
import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.RequestLayout;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.SolicitudProjection;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.utils.Constantes;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.UUID;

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

	@GetMapping(path = "/solicitudes", produces = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Page<SolicitudProjection>> getSolicitudes(@RequestParam("grupo") String grupo,
																	 @RequestParam(name = "idFormato", required = false) Integer idFormato,
																	 @RequestParam(name = "idEstatus", required = false) Integer idEstatus,
																	 @RequestParam(name = "descSolicitud", required = false) String descSolicitud,
																	 @ParameterObject PageParams pageParams) {
		String uuid = UUID.randomUUID().toString();
		log.info("getSolicitudes::REQUEST[{}]: {} {} {}", uuid, grupo, idFormato, pageParams);
		GenericResponse<Page<SolicitudProjection>> response = layoutInterfaceService.getSolicitudes(grupo, idFormato, idEstatus, descSolicitud, pageParams, uuid);
		log.info("getSolicitudes::RESPONSE[{}]: {}", uuid, response);
		return response;
	}

	@PostMapping(path = "/solicitudes/aprobar/fase", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Boolean> aprobarFaseSolicitud(@RequestBody AprobarFaseRequest request) {
		String uuid = UUID.randomUUID().toString();
		log.info("aprobarFaseSolicitud::REQUEST[{}]: {}", uuid, request);
		GenericResponse<Boolean> response = layoutInterfaceService.aprobarFaseSolicitud(request, uuid);
		log.info("aprobarFaseSolicitud::RESPONSE[{}]: {}", uuid, response);
		return response;
	}

	// Peticion para traer un layouts con base a su id Formato
	@GetMapping(path = "/obtener/layouts/estatus/{idFormato}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<Page<LayoutsModel>>  getLayoutsEstatus(@PathVariable("idFormato") long idFormato) {
		String idOperation = UUID.randomUUID().toString();
		LayoutsRequest repositoryRequest = new LayoutsRequest();
		repositoryRequest.setIdFormato(idFormato);
		PageParams pageParams  =new PageParams();
		log.info("request getLayoutsEstatus : idOperacion {},idFormato:{},{},{}",idOperation,idFormato,pageParams,repositoryRequest);
		Page<LayoutsModel> layouts = layoutInterfaceService.obtenerLayouts(repositoryRequest,pageParams,idOperation);
		log.info("response  getLayoutsEstatus  :idOperacion:{}.idFormato:{}.result:{}",idOperation,idFormato,layouts);
		return ResponseEntity.ok().body(layouts);
	}
	// Peticion para traer un layouts con base a su id layout
	@GetMapping(path = "/obtener/layout/{idLayout}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<LayoutsModel> getLayout(@PathVariable("idLayout") Integer idLayout) {
		String idOperation = UUID.randomUUID().toString();
		log.info("request getLayout : idOperacion {},idLayout:{},{}",idOperation,idLayout);
		LayoutsModel responseService = layoutInterfaceService.getLayout(idLayout);
		log.info("response  getLayoutsEstatus  :idOperacion:{}.idLayout:{}.result:{}",idOperation,idLayout,responseService);

		return ResponseEntity.ok().body(responseService);
	}
	// Peticion para actualizar layouts correspondiente al id de formato
	@PatchMapping(path = "/update/layout", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<HttpStatus> UpdateLayout(@RequestBody LayoutDTO layoutDTO) {
		log.info("MS para actualizar layouts correspondientes al id de formato: "+layoutDTO.getIdLayouts());
		LayoutsModel layoutsModel = layoutInterfaceService.getLayout(layoutDTO.getIdLayouts());
		layoutsModel.setIdEstatus(layoutDTO.getIdEstatus());
		layoutsModel.setComentarios(layoutDTO.getComentarios());
		layoutsModel.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
		layoutInterfaceService.updateLayout(layoutsModel);
		return ResponseEntity.ok().body(HttpStatus.OK);
	}
	// Peticion para guardar layouts con su informacion correspondiente
	@PostMapping(value = "/guardar/prototipos/descripcion", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE},  produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<HttpStatus> upload(RequestLayout request) {
		log.info("MS para guardar layouts correspondientes: "+request);

		if (request.getIdLayouts() == null) {
			LayoutsModel laymodel = new LayoutsModel();
			laymodel.setIdPrototipo(Integer.valueOf( request.getPrototipo()));
			log.info(request.getPrototipo());
			try {// Peticion para guardar el nombre de los archivos pdf y cad dentro de la base de datos
				request.getDescripcion().forEach(prototipo -> {
					log.info(prototipo.getOriginalFilename());
					if(prototipo.getOriginalFilename().contains(".cad") ||
							prototipo.getOriginalFilename().contains(".dxf") ||
							prototipo.getOriginalFilename().contains(".dwg")) {
						laymodel.setLayoutCad(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					}
					if (prototipo.getOriginalFilename().contains(".pdf") ) {
						laymodel.setLayoutPdf(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					}
// peticion que guarda el Estatus, Fecha, y el comentario de layout guardado correctamente
				});
				laymodel.setIdEstatus(estatusService.findByIdEstatus(0).get());
				Date fechaHoraActual = ScopeUtils.obtenerFechaActualMx();
				laymodel.setFechaCarga(fechaHoraActual);
				laymodel.setUltimaModificacion(fechaHoraActual);
				laymodel.setFlujoAprobacion("3,4,5,6");
				laymodel.setTipoSolicitud("LAYOUT");
				layoutInterfaceService.guardarLayouts(laymodel);
				log.info("Se guardo correctamente el layout.");
			} catch (NullPointerException e) {
				return ResponseEntity.badRequest().body(HttpStatus.BAD_REQUEST);
			}

		} else {
			LayoutsModel laymodel = layoutInterfaceService.getLayout(Integer.valueOf(request.getIdLayouts().toString()));
			laymodel.setIdPrototipo(Integer.valueOf(request.getPrototipo()));
			try {
				request.getDescripcion().forEach(prototipo -> {
					log.info(prototipo.getOriginalFilename());
					if (prototipo.getOriginalFilename().contains(".cad") ||
							prototipo.getOriginalFilename().contains(".dxf") ||
							prototipo.getOriginalFilename().contains(".dwg")) {
						laymodel.setLayoutCad(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					}
					if (prototipo.getOriginalFilename().contains(".pdf")) {
						laymodel.setLayoutPdf(prototipo.getOriginalFilename());
						layoutInterfaceService.blobPrototipos(prototipo);
					}

				});
				laymodel.setIdEstatus(estatusService.findByIdEstatus(0).get());
				laymodel.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
				laymodel.setTipoSolicitud(laymodel.getTipoSolicitud());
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
	public ResponseEntity<ByteArrayResource> descargarReporte(@PathVariable(name = "nombre") String nombre,
															  HttpServletResponse response, Model model) throws IOException {
		log.info("-::Archivo a descargar: " + nombre);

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

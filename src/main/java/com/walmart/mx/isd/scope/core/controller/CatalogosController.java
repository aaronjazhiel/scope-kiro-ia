package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.CatalogosDTO;
import com.walmart.mx.isd.scope.core.dto.ComboLayoutsCabeceraDto;
import com.walmart.mx.isd.scope.core.dto.DependenciasRequest;
import com.walmart.mx.isd.scope.core.dto.HistorialComentariosDTO;
import com.walmart.mx.isd.scope.core.dto.OrderDTO;
import com.walmart.mx.isd.scope.core.dto.OrderFullDTO;
import com.walmart.mx.isd.scope.core.dto.OrdersLayoutsDTO;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposPrincipalModel;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposSecundarioModel;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.CatalogosService;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;
import com.walmart.mx.isd.scope.core.services.historialComentarioService;
import com.walmart.mx.isd.scope.core.services.impl.ComboCabeceraRequest;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//Controlador de las peticiones http a la tabla catalogos
@RestController
@RequestMapping("/api")
@Slf4j
public class CatalogosController {
	// Autowired que inyecta las dependecias de la clase CatalogosService
	@Autowired
	CatalogosService catalogosService;
	// Autowired que inyecta las dependecias de la clase EstatusService
	@Autowired
	EstatusService estatusService;
	// Autowired que inyecta las dependecias de la clase ordersLayoutsCatalogsService
	@Autowired
	OrdersLayoutsCatalogsService ordersLayoutsCatalogsService;
	// Autowired que inyecta las dependecias de la clase historialComentarioService
	@Autowired
	historialComentarioService historialComentarioService;
	// Autowired que inyecta las dependecias de la clase layoutInterfaceService
	@Autowired
	LayoutInterfaceService layoutInterfaceService;

	@Autowired
	private JwtUtil jwtUtil;

	// Peticion que trae un prototipo por medio de su id
	@GetMapping(path = "/obtener/catalogo/{idPrototipo}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<ScCatalogosModel>> getCatalogo(@PathVariable("idPrototipo") long idPrototipo) {
		log.info("MS para buscar el catalogo correspondientes al idPrototipo: "+idPrototipo);
		return ResponseEntity.ok().body(catalogosService.findByIdPrototipo(idPrototipo));
	}
	// Peticion que guarda la orden de los catalogos solicitados al momento de crear la peticion
	@PostMapping(path = "/guardar/orden/catalogo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Boolean> saveOrderCatalogs(@RequestBody OrdersLayoutsDTO ordersLayoutsDTO) {
		log.info("Request:saveOrderCatalogs:{}",ordersLayoutsDTO );
		GenericResponse<Boolean> responseService = catalogosService.saveOrderCatalogs(ordersLayoutsDTO);
		log.info("response :saveOrderCatalogs:{}",responseService );
		return responseService;
	}

	// Peticion para buscar los aprobadores en la tabla catalogo
	@GetMapping(path = "/obtener/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<EstatusModel>> getCatalogoAprobadores() {
		log.info("MS para buscar el catalogo de aprobadores: ");

		List<Long> ids = new ArrayList<Long>();
		ids.add(3L);
		ids.add(4L);
		ids.add(5L);
		return ResponseEntity.ok().body(estatusService.findByIdEstatusAprobadores(ids));
	}

	// Peticion que trae una lista de layouts con base en su orden aprobada por los difetentes aprobadores
	@GetMapping(path = "/obtener/orden/catalogo", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<OrderFullDTO> getOrdenCatalogo(@RequestParam(name = "idLayout", required = true) Long idLayout,
														 @RequestParam(name = "grupo", required = true) String grupo) {
		log.info("MS para buscar la orden del catalogo del layout : " + idLayout);

		OrderFullDTO orderFullDTO = new OrderFullDTO();
		List<ScCatalogosModel> catalogosModels = new ArrayList<ScCatalogosModel>();
		List<Long> listRechazo = new ArrayList<Long>();
		orderFullDTO.setIdLayout(idLayout);

		LayoutsModel layout = layoutInterfaceService.getLayout(Integer.valueOf(idLayout.toString()));
		if (grupo.contains("APROBADOR")||grupo.equals("MX-SCOPE-ADMIN")&&layout.getRechazo()==null) {
			if (grupo.contains("PROTOTIPOS")||grupo.equals("MX-SCOPE-ADMIN")) {
				catalogosModels = catalogosService.findOrderCatalogs(idLayout);
			}else if (grupo.contains("PLATAFORMAS")) {
				catalogosModels = catalogosService.findOrderCatalogsPlataformas(idLayout);
			}else if (grupo.contains("GUIAS")) {
				catalogosModels = catalogosService.findOrderCatalogsGuiasMecanicas(idLayout);
			}else if (grupo.contains("TELECOMUNICACIONES")) {
				catalogosModels = catalogosService.findOrderCatalogsTelecomunicaciones(idLayout);
			}

		}else{
			// datos rechazados
			catalogosModels = catalogosService.findOrderCatalogs(idLayout);
			if (layout.getRechazo()!=null&&!layout.getRechazo().isEmpty()){
				listRechazo = Stream.of(layout.getRechazo().split(","))
						.map(Long::parseLong).collect(Collectors.toList());
				//Peticion que trae todos los Layouts con estatus aprobado del operador Plataformas
				List<String> rechazos = new ArrayList<String>();
				for (Long rechazo : listRechazo) {
					rechazos.add(estatusService.findByIdEstatus(Math.toIntExact(rechazo)).get().getDescEstatus());
				}
				orderFullDTO.setRechazos(rechazos);
			}

		}


		List<ScHistorialComentario> comentarios = historialComentarioService
				.findByOrderWithComments(idLayout);


/*
		if (layout.getRechazo() == null || layout.getRechazo().isEmpty()) {
			if (grupo.contains("APROBADOR")||grupo.equals("MX-SCOPE-ADMIN")) {
				if (grupo.contains("PROTOTIPOS")||grupo.equals("MX-SCOPE-ADMIN")) {
					catalogosModels = catalogosService.findOrderCatalogs(idLayout);
				}else if (grupo.contains("PLATAFORMAS")) {
					catalogosModels = catalogosService.findOrderCatalogsPlataformas(idLayout);
				}else if (grupo.contains("GUIAS")) {
					catalogosModels = catalogosService.findOrderCatalogsGuiasMecanicas(idLayout);
				}else if (grupo.contains("TELECOMUNICACIONES")) {
					catalogosModels = catalogosService.findOrderCatalogsTelecomunicaciones(idLayout);
				}
			}else {
				catalogosModels = catalogosService.findOrderCatalogs(idLayout);
			}
		}else {
			listRechazo = Stream.of(layout.getRechazo().split(","))
					.map(Long::parseLong).collect(Collectors.toList());
//Peticion que trae todos los Layouts con estatus aprobado del operador Plataformas
			List<String> rechazos = new ArrayList<String>();
			for (Long rechazo : listRechazo) {
				if (rechazo.equals(3L)) {
					rechazos.add(estatusService.findByIdEstatus(3).get().getDescEstatus());
					if (!grupo.contains("APROBADOR")) {
						catalogosModels.addAll(catalogosService.findOrderCatalogsPlataformas(idLayout));

					}
				}
				//Peticion que trae todos los Layouts con estatus aprobado del aprobador de Guias
				if (rechazo.equals(4L)) {
					rechazos.add(estatusService.findByIdEstatus(4).get().getDescEstatus());
					if (!grupo.contains("APROBADOR")) {
						catalogosModels.addAll(catalogosService.findOrderCatalogsTelecomunicaciones(idLayout));
					}
				}
//Peticion que trae todos los Layouts con estatus aprobado del aprobador de Telecomunicaciones				
				if (rechazo.equals(5L)) {
					rechazos.add(estatusService.findByIdEstatus(5).get().getDescEstatus());
					if (!grupo.contains("APROBADOR")) {
						catalogosModels = catalogosService.findOrderCatalogs(idLayout);
						catalogosModels.addAll(catalogosService.findOrderCatalogsGuiasMecanicas(idLayout));
					}
				}
			}
// Codigo que en caso de no ser aprobado, se mandara a este punto donde estara el estatus de Rechazo
			orderFullDTO.setRechazos(rechazos);

		}

 */


		if (layout.getEstadoAprobacion() == null|| layout.getEstadoAprobacion().isEmpty()) {
			List<Long> list = Stream.of(layout.getFlujoAprobacion().split(",")).map(Long::parseLong)
					.collect(Collectors.toList());
			if (listRechazo != null && !listRechazo.isEmpty()) {
				list.removeAll(listRechazo);
			}
			orderFullDTO.setFaltaAprobacion(estatusService.findByIdEstadoForOrder(list));
		} else {
			List<Long> listAprobacion = Stream.of(layout.getFlujoAprobacion().split(","))
					.map(Long::parseLong).collect(Collectors.toList());
			listAprobacion.sort(Collections.reverseOrder());
			List<Long> listEstado = Stream.of(layout.getEstadoAprobacion().split(","))
					.map(Long::parseLong).collect(Collectors.toList());
			listEstado.sort(Collections.reverseOrder());

			listAprobacion.removeAll(listEstado);
			listAprobacion.removeAll(listRechazo);
			if (!listAprobacion.isEmpty()) {
				orderFullDTO.setFaltaAprobacion(estatusService.findByIdEstadoForOrder(listAprobacion));
				orderFullDTO.setAprobados(estatusService.findByIdEstadoForOrder(listEstado));
			} else {
				orderFullDTO.setAprobados(estatusService.findByIdEstadoForOrder(listEstado));
			}

		}
		List<CatalogosDTO> listC = new ArrayList<CatalogosDTO>();
		catalogosModels.forEach(v ->{
			listC.add(new CatalogosDTO(v));

		});
		orderFullDTO.setCatalogosDTOs(listC);
		List<HistorialComentariosDTO> listH = new ArrayList<HistorialComentariosDTO>();
		comentarios.forEach(v ->{
			listH.add(new HistorialComentariosDTO(v));

		});
		orderFullDTO.setHistorialComentariosDTOs(listH);

		return ResponseEntity.ok().body(orderFullDTO);
	}
	// Codigo para actualizar una orden de solicitud
	@PatchMapping(path = "/update/order", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<HttpStatus> UpdateLayout(@RequestBody OrderDTO orderDTO) {
		ScHistorialComentario scHistorialComentario = new ScHistorialComentario();
		log.info("MS para actualizar orders correspondientes: "+orderDTO.getIdLayout());
		List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModel = ordersLayoutsCatalogsService.findById(orderDTO.getIdLayout());
		LayoutsModel layout = layoutInterfaceService.getLayout(Integer.valueOf(orderDTO.getIdLayout().toString()));

		layout = ScopeUtils.setEstadosAprobacion(layout, orderDTO);

		if (layout.getEstadoAprobacion() != null) {
			List<Long> listEstado = Stream.of(layout.
							getEstadoAprobacion().split(","))
					.map(Long::parseLong).collect(Collectors.toList());
			listEstado.sort(Collections.reverseOrder());
			List<Long> estatus= new ArrayList<Long>();
			estatus.add(6L);
			estatus.add(5L);
			estatus.add(4L);
			estatus.add(3L);
			if (listEstado.equals(estatus)) {
				ordersLayoutsCatalogsModel.forEach(v ->{
					v.setIdEstatus(estatusService.findByIdEstatus(1).get());

				});
			}
		}



		scHistorialComentario.setIdLayout(layout);
		scHistorialComentario.setComentario(orderDTO.getComentario());
		scHistorialComentario.setUsuario(orderDTO.getUsuario());
		scHistorialComentario.setFechaComentario(ScopeUtils.obtenerFechaActualMx());
		scHistorialComentario.setPerfilValidacion(orderDTO.getGrupo());
		//scHistorialComentario.setTipoSolicitud(grupo.equals("MX-SCOPE-ADMIN") ? perfilValidacion+"("+grupo+")" : perfilValidacion);
		scHistorialComentario.setTipoSolicitud("SCOPE");

		historialComentarioService.guardarComentario(scHistorialComentario);


		ordersLayoutsCatalogsService.updateOrder(ordersLayoutsCatalogsModel);
		return ResponseEntity.ok().body(HttpStatus.ACCEPTED);
	}


	@GetMapping(path = "/obtener/catalogo/principal", produces = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Page<ViewscEquiposPrincipalModel>> getCatalogoPadre(@RequestParam(name = "descCatalogo",required = false) String descCatalogo,
																			   @RequestParam(name = "idPrototipo",required = false) Integer idPrototipo,
																			   @ParameterObject PageParams pageParams) throws BusinessException {

		GenericResponse<Page<ViewscEquiposPrincipalModel>> responseService= catalogosService.getCatalogoPrincipal(descCatalogo,idPrototipo,pageParams);
		return responseService;
	}


	@GetMapping(path = "/obtener/catalogo/secundario", produces = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Page<ViewscEquiposSecundarioModel>> getCatalogo(@RequestParam(name = "idPrototipo",required = false) Integer idPrototipo,
																		  @RequestParam(name = "idCatalogo",required = false) Integer idCatalogo,
																		  @ParameterObject PageParams pageParams)  {

		GenericResponse<Page<ViewscEquiposSecundarioModel>> responseService= catalogosService.getCatalogoSecundario(idCatalogo,idPrototipo,pageParams);
		return responseService;
	}


	@PostMapping(path = "/modificar/catalogo/principal", produces = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Boolean> modificardependencias(@RequestBody DependenciasRequest request)  {
		 GenericResponse<Boolean> responseService= catalogosService.modificarDependencias(request);
		return responseService;
	}


	@PostMapping(path = "/guardar/orden/combo/catalogo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Boolean> saveOrderComboCatalogs( @Valid @RequestBody ComboCabeceraRequest comboCabeceraRequest) {
		log.info("Request:saveOrderComboCatalogs:{}",comboCabeceraRequest );
		GenericResponse<Boolean> responseService = catalogosService.saveOrderComboCatalogs(comboCabeceraRequest);
		log.info("response :saveOrderComboCatalogs:{}",responseService );
		return responseService;
	}

	@GetMapping(path = "/obtener/orden/combo/catalogo", produces = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<Page<ComboLayoutsCabeceraDto>>getOrderComboCatalogs(@RequestParam(name = "idLayout", required = false) Integer idLayout,
																				@RequestParam(name = "grupo", required = false) String grupo,
																			   @ParameterObject PageParams pageParams) {

		log.info("Request:getOrderComboCatalog:{}",idLayout );
		 GenericResponse<Page<ComboLayoutsCabeceraDto>> responseService = catalogosService.getOrderComboCatalogs(idLayout,grupo,pageParams);
		log.info("response :getOrderComboCatalog:{}",responseService.getResult() );
		return responseService;
	}

}

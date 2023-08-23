package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.walmart.mx.isd.scope.core.dto.CatalogosDTO;
import com.walmart.mx.isd.scope.core.dto.HistorialComentariosDTO;
import com.walmart.mx.isd.scope.core.dto.OrderCatalogDTO;
import com.walmart.mx.isd.scope.core.dto.OrderDTO;
import com.walmart.mx.isd.scope.core.dto.OrderFullDTO;
import com.walmart.mx.isd.scope.core.dto.OrdersLayoutsDTO;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import com.walmart.mx.isd.scope.core.services.CatalogosService;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;
import com.walmart.mx.isd.scope.core.services.historialComentarioService;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
public class CatalogosController {
	
	@Autowired
	CatalogosService catalogosService;
	
	@Autowired
	EstatusService estatusService;
	
	@Autowired
	OrdersLayoutsCatalogsService ordersLayoutsCatalogsService;
	
	@Autowired
	historialComentarioService historialComentarioService;
	
	@Autowired
	LayoutInterfaceService layoutInterfaceService;
	
	@GetMapping(path = "/obtener/catalogo/{idPrototipo}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<ScCatalogosModel>> getCatalogo(@PathVariable("idPrototipo") long idPrototipo) {
		log.info("MS para buscar el catalogo correspondientes al idPrototipo: "+idPrototipo);
		return ResponseEntity.ok().body(catalogosService.findByIdPrototipo(idPrototipo));
	}
	
	@PostMapping(path = "/guardar/orden/catalogo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<HttpStatus> saveOrderCatalogs(@RequestBody OrdersLayoutsDTO ordersLayoutsDTO) {
		log.info("MS para guardar la orden de los catalogo:" );
		List<OrdersLayoutsCatalogsModel> orders = new ArrayList<OrdersLayoutsCatalogsModel>();
		ordersLayoutsDTO.getOrders().forEach(v ->{
			OrdersLayoutsCatalogsModel ordersLayouts = new OrdersLayoutsCatalogsModel();
			ordersLayouts.setIdLayouts(v.getIdLayouts());
			ordersLayouts.setIdCatalogo(v.getIdCatalogo());
			ordersLayouts.setIdEstatus(estatusService.findByIdEstatus(0L).get());
			ordersLayouts.setCantidadDispositivos(v.getCantidadDispositivos());
			orders.add(ordersLayouts);
		});
		
		log.info("Se guardara la orden correspondiente:");
		ordersLayoutsCatalogsService.guardarOrden(orders);	
		return ResponseEntity.ok().body(HttpStatus.CREATED);
	}
	
	@GetMapping(path = "/obtener/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<EstatusModel>> getCatalogoAprobadores() {
		log.info("MS para buscar el catalogo de aprobadores: ");
		List<Long> ids = new ArrayList<Long>();
		ids.add(3L);
		ids.add(4L);
		ids.add(5L);
		return ResponseEntity.ok().body(estatusService.findByIdEstatusAprobadores(ids));
	}
	
	
	@PostMapping(path = "/obtener/orden/catalogo", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<OrderFullDTO> getOrdenCatalogo(@RequestBody OrderCatalogDTO catalogDTO) {
		log.info("MS para buscar la orden del catalogo del layout : " + catalogDTO.getIdLayout());
		OrderFullDTO orderFullDTO = new OrderFullDTO();
		List<ScCatalogosModel> catalogosModels = new ArrayList<ScCatalogosModel>();
		orderFullDTO.setIdLayout(catalogDTO.getIdLayout());
		if (catalogDTO.getGrupo().contains("APROBADOR")) {
			if (catalogDTO.getGrupo().contains("PROTOTIPOS")) {
				catalogosModels = catalogosService.findOrderCatalogs(catalogDTO.getIdLayout());
			}else if (catalogDTO.getGrupo().contains("PLATAFORMAS")) {
				catalogosModels = catalogosService.findOrderCatalogsPlataformas(catalogDTO.getIdLayout());
			}else if (catalogDTO.getGrupo().contains("GUIAS")) {
				catalogosModels = catalogosService.findOrderCatalogsGuiasMecanicas(catalogDTO.getIdLayout());
			}else if (catalogDTO.getGrupo().contains("TELECOMUNICACIONES")) {
				catalogosModels = catalogosService.findOrderCatalogsTelecomunicaciones(catalogDTO.getIdLayout());
			}
		}else {
//			catalogosModels = catalogosService.findOrderCatalogs(catalogDTO.getIdLayout());
			LayoutsModel layout = layoutInterfaceService.getLayout(Integer.valueOf(catalogDTO.getIdLayout().toString()));
//			List<Long> idOrders = catalogosModels.stream().map(ScCatalogosModel::getIdOrder).collect(Collectors.toList());
//			List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModel = ordersLayoutsCatalogsService
//					.findById(idOrders);
			
			
			
			
			if (layout.getRechazo() == null || layout.getRechazo().isEmpty()) {
				catalogosModels = catalogosService.findOrderCatalogs(catalogDTO.getIdLayout());
			}else {
				List<Long> listRechazo = Stream.of(layout.getRechazo().split(","))
						.map(Long::parseLong).collect(Collectors.toList());
				
				for (Long rechazo : listRechazo) {
					if (rechazo.equals(3L)) {
						catalogosModels.addAll(catalogosService.findOrderCatalogsPlataformas(catalogDTO.getIdLayout()));
					}
					if (rechazo.equals(4L)) {
						catalogosModels.addAll(catalogosService.findOrderCatalogsTelecomunicaciones(catalogDTO.getIdLayout()));
					}
					if (rechazo.equals(5L)) {
						catalogosModels.addAll(catalogosService.findOrderCatalogsGuiasMecanicas(catalogDTO.getIdLayout()));
					}
				}
					
				

			}
		}
		
		
		
//		List<Long> idOrders = catalogosModels.stream().map(ScCatalogosModel::getIdOrder).collect(Collectors.toList());
//		List<OrdersLayoutsCatalogsModel>  ordersLayoutsCatalogsModel = ordersLayoutsCatalogsService
//				.findById(idOrders);
		List<ScHistorialComentario> comentarios = historialComentarioService
				.findByOrderWithComments(catalogDTO.getIdLayout());
		LayoutsModel layout = layoutInterfaceService.getLayout(Integer.valueOf(catalogDTO.getIdLayout().toString()));

		if (layout.getEstadoAprobacion() == null
				|| layout.getEstadoAprobacion().isEmpty()) {
			List<Long> list = Stream.of(layout.getFlujoAprobacion().split(",")).map(Long::parseLong)
					.collect(Collectors.toList());
			orderFullDTO.setFaltaAprobacion(estatusService.findByIdEstadoForOrder(list));
		} else {
			List<Long> listAprobacion = Stream.of(layout.getFlujoAprobacion().split(","))
					.map(Long::parseLong).collect(Collectors.toList());
			listAprobacion.sort(Collections.reverseOrder());
			List<Long> listEstado = Stream.of(layout.getEstadoAprobacion().split(","))
					.map(Long::parseLong).collect(Collectors.toList());
			listEstado.sort(Collections.reverseOrder());

			listAprobacion.removeAll(listEstado);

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
	
	@PatchMapping(path = "/update/order", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<HttpStatus> UpdateLayout(@RequestBody OrderDTO orderDTO) {
		ScHistorialComentario scHistorialComentario = new ScHistorialComentario();
		log.info("MS para actualizar orders correspondientes: "+orderDTO.getIdLayout());
		List<OrdersLayoutsCatalogsModel> ordersLayoutsCatalogsModel = ordersLayoutsCatalogsService.findById(orderDTO.getIdLayout());
		LayoutsModel layout = layoutInterfaceService.getLayout(Integer.valueOf(orderDTO.getIdLayout().toString()));

		layout = ScopeUtils.setEstadosAprobacion(layout, orderDTO);
		
		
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
				v.setIdEstatus(estatusService.findByIdEstatus(1L).get());

			});
		}
		
		scHistorialComentario.setIdLayout(layout);
		scHistorialComentario.setComentario(orderDTO.getComentario());
		scHistorialComentario.setUsuario(orderDTO.getUsuario());
		scHistorialComentario.setFechaComentario(ScopeUtils.obtenerFechaActualMx());
		historialComentarioService.guardarComentario(scHistorialComentario);
		ordersLayoutsCatalogsService.updateOrder(ordersLayoutsCatalogsModel);
		return ResponseEntity.ok().body(HttpStatus.ACCEPTED);
	}

}

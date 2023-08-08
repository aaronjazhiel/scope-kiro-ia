package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.walmart.mx.isd.scope.core.dto.OrdersLayoutsDTO;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.services.CatalogosService;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;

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
			ordersLayouts.setFlujoAprobacion(ordersLayoutsDTO.getFlujoAprobacion().concat(",").concat("6"));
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
	

}

package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//Controlador de las peticiones http a la tabla catalogos
@RestController
@RequestMapping("/api")
@Slf4j
public class OrdersLayoutsCatalogsController {
// Autowired que inyecta las dependecias de la clase ordersLayoutsCatalogsService
    @Autowired
    OrdersLayoutsCatalogsService ordersLayoutsCatalogsService;
// Autowired que inyecta las dependecias de la clase layoutInterfaceService
    @Autowired
    LayoutInterfaceService layoutInterfaceService;
    
	@Autowired
	private JwtUtil jwtUtil;
    
//codigo para buscar las notificaciones de los layouts
    @GetMapping(path = "/obtener/estatus/ordenes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LayoutsModel>> getEstatus() {
        log.info("Se buscaran las notificaciones correspondientes");
        return ResponseEntity.ok().body(layoutInterfaceService.LayoutsEstatusAprobaciones());

    }

}

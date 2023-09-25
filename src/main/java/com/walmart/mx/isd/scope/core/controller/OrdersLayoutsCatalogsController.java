package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;

import lombok.extern.slf4j.Slf4j;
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
//codigo para buscar las notificaciones de los layouts
    @GetMapping(path = "/obtener/estatus/ordenes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LayoutsModel>> getEstatus() {
        log.info("Se buscaran las notificaciones correspondientes");
        return ResponseEntity.ok().body(layoutInterfaceService.LayoutsEstatusAprobaciones());

    }

}

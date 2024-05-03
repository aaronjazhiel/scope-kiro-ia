package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimbusds.jose.util.StandardCharset;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.OrdersLayoutsCatalogsService;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;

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
    
	@Autowired
	private JwtUtil jwtUtil;
    
//codigo para buscar las notificaciones de los layouts
    @GetMapping(path = "/obtener/estatus/ordenes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<LayoutsModel>> getEstatus(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire) {
        log.info("Se buscaran las notificaciones correspondientes");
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
        return ResponseEntity.ok().body(layoutInterfaceService.LayoutsEstatusAprobaciones());

    }

}

package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.services.PrototipoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Controlador de las peticiones http a la tabla catalogos
@RestController
@RequestMapping("/api")
@Slf4j
public class PrototipoController {
    // Autowired que inyecta las dependecias de la clase prototipoService
    @Autowired
    PrototipoService prototipoService;

    // Peticion que Busca los protitipos con base en su id de formato
    @GetMapping(path = "/obtener/prototipos/{idFormato}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PrototipoModelo>> prototipos(@PathVariable("idFormato") long idFormato) {
        log.info("MS para buscar prototipos correspondientes al id de formato: " + idFormato);
        return ResponseEntity.ok().body(prototipoService.getPrototipos(idFormato));
    }

    // Peticion que Busca los protitipos con base en su id de formato
    @GetMapping(path = "/obtener/prototipos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PrototipoModelo>> getprototipos(String idFormato) {
        log.info("getprototipos::Request ");
        return ResponseEntity.ok().body(prototipoService.getPrototipos(idFormato));
    }
}

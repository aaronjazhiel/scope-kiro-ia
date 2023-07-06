package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.azure.core.annotation.PathParam;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.services.PrototipoService;

@RestController
@RequestMapping("/SC_PROTOTIPOS")
public class PrototipoController {
	@Autowired
	PrototipoService prototipoService;
	
	
	@GetMapping(path = "/obtener/{id}")
	public List<PrototipoModelo> prototipos(@PathVariable("id") long ID_PROTOTIPO ){
		return prototipoService.getPrototipos(ID_PROTOTIPO);
	}
}
	
package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.GruposService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.UsuariosService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api")
public class LoginController   extends BaseController {



	@Autowired
	GruposService gruposService;

	// Autowired que inyecta las dependecias de la clase layoutInterfaceService
	@Autowired
	LayoutInterfaceService layoutInterfaceService;
	// Autowired que inyecta las dependecias de la clase usuariosService
	@Autowired
	UsuariosService usuariosService;
	// Autowired que inyecta las dependecias de la clase estatusService
	@Autowired
	EstatusService estatusService;




	// codigo que permite el perfilamiente de los diferentes usuarios dentro de la base de datos
	@GetMapping(value = "/perfilamiento", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil(@RequestParam (name = "grupo") String grupo) {
		List<String> grupos = new ArrayList<String>();
		grupos.add(grupo.toString());
		log.info("Buscara los formatos del grupo: "+gruposService.findByDesc(grupos).size() + " - " + grupo.toString());
		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));

	}
	// codigo que permite el perfilamiente de los diferentes usuarios aprobadores dentro de la base de datos

	@GetMapping(value = "/perfilamiento/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Page<LayoutsModel>> getPerfilAprobadores() {
		String idOperation = UUID.randomUUID().toString();
		LayoutsRequest repositoryRequest= new LayoutsRequest();
		PageParams pageParams = new PageParams();
		log.info("request getPerfilAprobadores : idOperacion {},idFormato:{},{},{}",idOperation,pageParams,repositoryRequest);
		Page<LayoutsModel> layouts = layoutInterfaceService.obtenerLayouts(repositoryRequest,pageParams,idOperation);
		log.info("response getPerfilAprobadores : idOperacion {},result::{},{}",idOperation,layouts);

		return ResponseEntity.ok().body(layouts);

	}
	// codigo que permite el perfilamiente de los diferentes usuarios de compras dentro de la base de datos
	@GetMapping(value = "/perfilamiento/compras", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Page<LayoutsModel>> getPerfilCompras() {
		String idOperation = UUID.randomUUID().toString();
		PageParams pageParams = new PageParams();
		LayoutsRequest repositoryRequest= new LayoutsRequest();
		repositoryRequest.setEstado(1L);
		log.info("request getPerfilCompras : idOperacion {},idFormato:{},{},{}",idOperation,pageParams,repositoryRequest);
		Page<LayoutsModel> layouts = layoutInterfaceService.obtenerLayouts(repositoryRequest,pageParams,idOperation);
		log.info("response getPerfilCompras : idOperacion {},result::{},{}",idOperation,layouts);
		return ResponseEntity.ok().body(layouts);

	}
	// codigo que permite el perfilamiente de los diferentes usuarios aprobadores dentro de la base de datos
	@GetMapping(value = "/perfilamiento/aprobadores/catalogos", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Page<LayoutsModel>> getPerfilAprobadoresCatalogos() {
		String idOperation = UUID.randomUUID().toString();
		PageParams pageParams = new PageParams();
		LayoutsRequest repositoryRequest= new LayoutsRequest();
		repositoryRequest.setProbadoresCatalogo(true);
		log.info("request getPerfilAprobadoresCatalogos : idOperacion {},idFormato:{},{},{}",idOperation,pageParams,repositoryRequest);
		Page<LayoutsModel> layouts = layoutInterfaceService.obtenerLayouts(repositoryRequest,pageParams,idOperation);
		log.info("response getPerfilAprobadoresCatalogos : idOperacion {},result::{},{}",idOperation,layouts);
		return ResponseEntity.ok().body(layouts);
	}


	@GetMapping(path = "/userInfo", produces = MediaType.APPLICATION_JSON_VALUE)
	public GenericResponse<UserInfoResponse> getUserInfo(Authentication authentication)  {
		GenericResponse<UserInfoResponse> response = null;
		authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication instanceof BearerTokenAuthentication) {
			BearerTokenAuthentication bearerTokenAuth = (BearerTokenAuthentication) authentication;

			// Obtener el token directamente desde BearerTokenAuthentication
			String accessToken = bearerTokenAuth.getToken().getTokenValue();
			response = usuariosService.getUserInfoSso(accessToken);

		}else{
			response.setCode(-1);
			response.setMessage("Error De Autenticacion");

		}

		return response;
	}
}


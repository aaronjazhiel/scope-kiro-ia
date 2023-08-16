package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
import com.walmart.mx.isd.scope.core.services.GruposService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class LoginController /* implements AuthenticationSuccessHandler */ {

	@Value("${success.login}")
	private String successLogin;

	@Value("${success.logout}")
	private String successLogout;

	@Autowired
	GruposService gruposService;

	@GetMapping(path =  "/oauth-login", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<UserInfoResponse> login() {

		final DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder.getContext().getAuthentication()
				.getPrincipal();

		log.info("usr: {}", principal);
		Map<String, Object> attr = principal.getAttributes();
		List<String> groups = new ArrayList<>();

		DefaultOidcUser defaultOidcUser = ((DefaultOidcUser) principal);
		if (attr.get("memberOf") != null) {
			String[] groupsArray = attr.get("memberOf").toString().split(",");
			for (int i = 0; i < groupsArray.length; i++) {
				String grupo = groupsArray[i];
				String grupoLimpio = grupo.replaceFirst("\\[", "").replaceFirst("\\]", "").trim();
				groups.add(grupoLimpio);
			}

		} else {
			String[] aD = { "MX-SCOPE-W2" };
			groups = Arrays.asList(aD);
		}
		List<GruposNegociosFormatosModel> permisos = gruposService.findByDesc(groups);
		UserInfoResponse userResponse = new UserInfoResponse(principal.getName(), groups, true,permisos);

	

		return ResponseEntity.ok().body(userResponse);
	}


	@GetMapping(value = "/api/perfilamiento", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil(@RequestParam (name = "grupo") String grupo) {
		List<String> grupos = new ArrayList<String>();
		grupos.add(grupo.toString());
		log.info("Buscara los formatos del grupo: "+gruposService.findByDesc(grupos).size());
		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));

	}
	
//	@GetMapping(value = "/api/perfilamiento/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
//	public ResponseEntity<List<EstatusModel>> getPerfilAprobadores(@RequestParam (name = "grupo") String grupo) {
//		
//		log.info("Buscara los formatos del grupo: "+gruposService.findByDesc(grupos).size());
//		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));
//
//	}
}

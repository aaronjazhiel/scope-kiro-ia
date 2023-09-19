package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.GruposService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.UsuariosService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class LoginController /* implements AuthenticationSuccessHandler */ {

	@Value("${success.login}")
	private String successLogin;

	@Value("${success.logout}")
	private String successLogout;
	

	@Value("${success.error}")
	private String successError;

	@Autowired
	GruposService gruposService;
	
	@Autowired 
	LayoutInterfaceService layoutInterfaceService;
	
	@Autowired
	UsuariosService usuariosService;
	
	@Autowired
	EstatusService estatusService;
	
	 @GetMapping("/oauth-login")
		public RedirectView login(final RedirectAttributes attributes, final HttpServletRequest req) {

			final DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder.getContext().getAuthentication()
					.getPrincipal();

			log.info("usr: {}", principal);
			
			if (principal instanceof DefaultOidcUser) {
				
				Map<String, Object> attr = principal.getAttributes();
					List<String> groups = new ArrayList<>();

					
					if (attr.get("memberOf") != null) {
						String[] groupsArray = attr.get("memberOf").toString().split(",");
						for (int i = 0; i < groupsArray.length; i++) {
							String grupo = groupsArray[i];
							String grupoLimpio = grupo.replaceFirst("\\[", "").replaceFirst("\\]", "").trim();
							groups.add(grupoLimpio);
						}

					} else {
						
						groups.add(usuariosService.findByUsuario(principal.getName()));
						
					}
					
					if (groups.isEmpty()) {
						return new RedirectView(successError);
					}
					
					UserInfoResponse userInfoResponse = UserInfoResponse.builder().grupo(groups).username(principal.getNickName())
							.email(principal.getPreferredUsername()).build();

					String info = userInfoResponse.toString();
//					String infoEncode = Base64.getEncoder().encodeToString(info.getBytes());

					attributes.addAttribute("x", info);
			}


			return new RedirectView(successLogin);
		}


	@GetMapping(value = "/api/perfilamiento", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil(@RequestParam (name = "grupo") String grupo) {
		List<String> grupos = new ArrayList<String>();
		grupos.add(grupo.toString());
		log.info("Buscara los formatos del grupo: "+gruposService.findByDesc(grupos).size());
		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));

	}
	
	@GetMapping(value = "/api/perfilamiento/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<LayoutsModel>> getPerfilAprobadores() {
		log.info("Buscara las solicitudes para los aprobadores SCOPE: ");
		List<LayoutsModel> layouts = layoutInterfaceService.getSolicitudesAprobadores();
		layouts.forEach(v -> {
			v.setDescEstatus(estatusService.findByIdEstatus(v.getIdEstatus().getIdEstatus()).get().getDescEstatus());
		});
		return ResponseEntity.ok().body(layouts);

	}
	
	@GetMapping(value = "/api/perfilamiento/compras", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<LayoutsModel>> getPerfilCompras() {
		log.info("Buscara las solicitudes para compras: ");
		List<LayoutsModel> layouts = layoutInterfaceService.getSolicitudesCompras();
		layouts.forEach(v -> {
			v.setDescEstatus(estatusService.findByIdEstatus(v.getIdEstatus().getIdEstatus()).get().getDescEstatus());
		});
		return ResponseEntity.ok().body(layouts);

	}
	
	@GetMapping(value = "/api/perfilamiento/aprobadores/catalogos", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<LayoutsModel>> getPerfilAprobadoresCatalogos() {
		log.info("Buscara las solicitudes para los aprobadores SCOPE de catalogos: ");
		return ResponseEntity.ok().body(layoutInterfaceService.getSolicitudesAprobadoresCatalogos());

	}
}

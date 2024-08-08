package com.walmart.mx.isd.scope.core.controller;

import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.model.GrupoModel;
import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.GruposService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.TokenService;
import com.walmart.mx.isd.scope.core.services.UsuariosService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;

//Controlador de las peticiones http a la tabla Login
@Slf4j
@RestController
public class LoginController /* implements AuthenticationSuccessHandler */ {
	private final OAuth2AuthorizedClientService authorizedClientService;
	// peticion para asignar valores predeterminados a una clase, en este caso, para el inicio de sesion
	@Value("${success.login}")
	private String successLogin;
	// peticion para asignar valores predeterminados a una clase, en este caso, para el cierre de sesion
	@Value("${success.logout}")
	private String successLogout;

	@Value("${back.login}")
	private String backLogin;

	@Value("${service.scope.use-groups-ad}")
	private String useGroupsAD;

	// peticion para asignar valores predeterminados a una clase, en este caso, para el error de sesion
	@Value("${success.error}")
	private String successError;
	// Autowired que inyecta las dependecias de la clase gruposService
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

	@Autowired
	TokenService tokenService;

	@Autowired
	Utileria utileria;

//codigo para el inicio de sesion de los deferentes usuarios

	public LoginController(OAuth2AuthorizedClientService authorizedClientService) {
		this.authorizedClientService = authorizedClientService;
	}

	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

	@GetMapping("/oauth-login")
	public RedirectView login(final RedirectAttributes attributes, final HttpServletRequest req) throws ParseException {
		log.info("useGroupsAD:{}",useGroupsAD);
		boolean userGroupAddBol= Boolean.parseBoolean(useGroupsAD.toLowerCase());
		log.info("userGroupAddBol:{}",userGroupAddBol);
		final DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		log.info("usr: {}", principal);
		String grupo = null;
		if (principal instanceof DefaultOidcUser) {

			Map<String, Object> attr = principal.getAttributes();
			String attrName = attr.get("sAMAccountName").toString();
			List<String> groups = new ArrayList<>();
			if (userGroupAddBol) {
				utileria.LoadCatalogoGrupo();
				if (attr.get("memberOf") != null) {
					String[] groupsArray = attr.get("memberOf").toString().split(",");
					log.info("LoginController grupos iniciales  memberOf :{}",attr.get("memberOf"));
					for (int i = 0; i < groupsArray.length; i++) {
						grupo = groupsArray[i];
						String grupoLimpio = grupo.replaceFirst("\\[", "").replaceFirst("\\]", "").trim();
						groups.add(grupoLimpio);
					}
				}
				log.info("LoginController  validacion de grupos :{}",groups);
				groups = utileria.getCatGrupo(groups);
				log.info("LoginController grupo Final prioridad :{}",groups);

			} else {
				grupo = usuariosService.findByUsuario(attrName.trim()) == null ?
						null : usuariosService.findByUsuario(attrName.trim());
				if (grupo != null )
					groups.add(grupo);
			}

			if (groups == null || groups.isEmpty()) {
				log.error("LoginController   el usuario no tiene permisos para acceder al aplicativo :{}",groups);
				return new RedirectView(successLogout);
			}

			UserInfoResponse userInfoResponse = UserInfoResponse.builder().grupo(groups).username(principal.getNickName())
					.email(attrName).build();
			OAuth2AuthorizedClient authorizedClient = tokenService.getInfoResponse();

			if (authorizedClient == null || authorizedClient.getAccessToken() == null){
				log.error("LoginController authorizedClient no se autentica correctamente: {}", attrName);
				return new RedirectView(backLogin);
			}

			String info = userInfoResponse.toString();
			String infoEncode = Base64.getEncoder().encodeToString(info.getBytes());
			Base64.getDecoder().decode(infoEncode.getBytes());
			attributes.addAttribute("x", infoEncode);
			attributes.addAttribute("token", authorizedClient.getAccessToken().getTokenValue());
			attributes.addAttribute("refreshToken", authorizedClient.getRefreshToken().getTokenValue());
			attributes.addAttribute("expiresAt", authorizedClient.getAccessToken().getExpiresAt().getEpochSecond());

		}
		return new RedirectView(successLogin);
	}

	// codigo que permite el perfilamiente de los diferentes usuarios dentro de la base de datos
	@GetMapping(value = "/api/perfilamiento", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil(@RequestParam (name = "grupo") String grupo) {
		List<String> grupos = new ArrayList<String>();
		grupos.add(grupo.toString());
		log.info("Buscara los formatos del grupo: "+gruposService.findByDesc(grupos).size() + " - " + grupo.toString());
		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));

	}
	// codigo que permite el perfilamiente de los diferentes usuarios aprobadores dentro de la base de datos

	@GetMapping(value = "/api/perfilamiento/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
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
	@GetMapping(value = "/api/perfilamiento/compras", produces = MediaType.APPLICATION_JSON_VALUE)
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
	@GetMapping(value = "/api/perfilamiento/aprobadores/catalogos", produces = MediaType.APPLICATION_JSON_VALUE)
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


	@GetMapping(value = "/error", produces = MediaType.APPLICATION_JSON_VALUE)
	public String error() {
		return "Access denied";

	}
}

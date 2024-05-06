package com.walmart.mx.isd.scope.core.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.nimbusds.jose.util.StandardCharset;
import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.ScUsuarios;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.GruposService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.services.UsuariosService;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;

import lombok.extern.slf4j.Slf4j;
//Controlador de las peticiones http a la tabla Login
@Slf4j
@RestController
public class LoginController /* implements AuthenticationSuccessHandler */ {
// peticion para asignar valores predeterminados a una clase, en este caso, para el inicio de sesion
	@Value("${success.login}")
	private String successLogin;
// peticion para asignar valores predeterminados a una clase, en este caso, para el cierre de sesion
	@Value("${success.logout}")
	private String successLogout;
	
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
//codigo para el inicio de sesion de los deferentes usuarios
	
	@Autowired
	private JwtUtil jwtUtil;
	
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
	
	 @GetMapping("/oauth-login")
		public RedirectView login(final RedirectAttributes attributes, final HttpServletRequest req) throws ParseException {

			final DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder.getContext().getAuthentication()
					.getPrincipal();

			log.info("usr: {}", principal);
			
			if (principal instanceof DefaultOidcUser) {
				
				Map<String, Object> attr = principal.getAttributes();
				String attrName = attr.get("sAMAccountName").toString();
					List<String> groups = new ArrayList<>();

					
					if (attr.get("memberOf") != null) {
						String[] groupsArray = attr.get("memberOf").toString().split(",");
						for (int i = 0; i < groupsArray.length; i++) {
							String grupo = groupsArray[i];
							String grupoLimpio = grupo.replaceFirst("\\[", "").replaceFirst("\\]", "").trim();
							groups.add(grupoLimpio);
						}

					} else {
						
						String grupo = usuariosService.findByUsuario(attrName.trim()) == null ? 
								null : usuariosService.findByUsuario(attrName.trim());
						if (grupo != null )
							groups.add(grupo);		
					}
					
					if (groups == null || groups.isEmpty()) {
						return new RedirectView(successError);
					}
					
					UserInfoResponse userInfoResponse = UserInfoResponse.builder().grupo(groups).username(principal.getNickName())
							.email(attrName).build();

					String info = userInfoResponse.toString();
					String infoEncode = Base64.getEncoder().encodeToString(info.getBytes());
					Base64.getDecoder().decode(infoEncode.getBytes());

					attributes.addAttribute("x", infoEncode);
					OidcIdToken token = principal.getIdToken();
					Date myDate = Date.from(token.getExpiresAt());
					String expire = Base64.getEncoder().encodeToString(formatter.format(myDate).getBytes());
					log.info("Token del usuario: "+ principal.getPreferredUsername() + " - "+ token.getTokenValue());
					log.info("tokenExpire: "+formatter.format(myDate));
					attributes.addAttribute("token", token.getTokenValue());
					attributes.addAttribute("expire", expire);
					
					log.info("name: "+attr.get("sAMAccountName").toString());
					ScUsuarios usuarioLogueado = usuariosService.loadByUsuario(attrName.trim()) ;
					
					if (usuarioLogueado == null) {
						log.info("Usuario no encontrado");
						return new RedirectView(successError);
					}
					
					usuarioLogueado.setToken(token.getTokenValue());
					usuariosService.saveUsuario(usuarioLogueado);
					log.info(attributes.toString());
					
			}


			return new RedirectView(successLogin);
		}

// codigo que permite el perfilamiente de los diferentes usuarios dentro de la base de datos
	@GetMapping(value = "/api/perfilamiento", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire,@RequestParam (name = "grupo") String grupo) {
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
		List<String> grupos = new ArrayList<String>();
		grupos.add(grupo.toString());
		log.info("Buscara los formatos del grupo: "+gruposService.findByDesc(grupos).size() + " - " + grupo.toString());
		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));

	}
// codigo que permite el perfilamiente de los diferentes usuarios aprobadores dentro de la base de datos
	@GetMapping(value = "/api/perfilamiento/aprobadores", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<LayoutsModel>> getPerfilAprobadores(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire) {
		log.info("Buscara las solicitudes para los aprobadores SCOPE: ");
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
		List<LayoutsModel> layouts = layoutInterfaceService.getSolicitudesAprobadores();
		layouts.forEach(v -> {
			v.setDescEstatus(estatusService.findByIdEstatus(v.getIdEstatus().getIdEstatus()).get().getDescEstatus());
		});
		return ResponseEntity.ok().body(layouts);

	}
// codigo que permite el perfilamiente de los diferentes usuarios de compras dentro de la base de datos	
	@GetMapping(value = "/api/perfilamiento/compras", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<LayoutsModel>> getPerfilCompras(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire) {
		log.info("Buscara las solicitudes para compras: ");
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
		List<LayoutsModel> layouts = layoutInterfaceService.getSolicitudesCompras();
		layouts.forEach(v -> {
			v.setDescEstatus(estatusService.findByIdEstatus(v.getIdEstatus().getIdEstatus()).get().getDescEstatus());
		});
		return ResponseEntity.ok().body(layouts);

	}
// codigo que permite el perfilamiente de los diferentes usuarios aprobadores dentro de la base de datos	
	@GetMapping(value = "/api/perfilamiento/aprobadores/catalogos", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<LayoutsModel>> getPerfilAprobadoresCatalogos(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire) {
		log.info("Buscara las solicitudes para los aprobadores SCOPE de catalogos: ");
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
		return ResponseEntity.ok().body(layoutInterfaceService.getSolicitudesAprobadoresCatalogos());

	}
	

	@GetMapping(value = "/error", produces = MediaType.APPLICATION_JSON_VALUE)
	public String error() {
		return "Access denied";

	}
}

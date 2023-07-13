package com.walmart.mx.isd.scope.core.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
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

	@GetMapping("/oauth-login")
	public RedirectView login(final RedirectAttributes attributes, final HttpServletRequest req) {

		final DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder.getContext().getAuthentication()
				.getPrincipal();

		log.info("usr: {}", principal);

		Map<String, Object> attr = principal.getAttributes();

		String id = (String) attr.get("sAMAccountName");

		Optional<Cookie> session = Arrays.stream(req.getCookies()).filter(c -> c.getName().equals("JSESSIONID"))
				.findFirst();

		session.ifPresent(s -> {
			String[] aD = { "MX-SCOPE-B3" };
			UserInfoResponse userInfoResponse = UserInfoResponse.builder().id(id).username(principal.getName())
					.memeberOf(attr.get("memberOf") == null ? aD : attr.get("memberOf").toString().split(","))
					.session(s.getValue()).build();

			String info = userInfoResponse.toString();
			String infoEncode = Base64.getEncoder().encodeToString(info.getBytes());

			attributes.addAttribute("x", infoEncode);
		});

		return new RedirectView(successLogin);
	}

//	@PostMapping(value = "/api/perfilamiento", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
//	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil(@RequestBody UserInfoResponse userInfoResponse) {
//		List<String> grupos = new ArrayList<String>();
//		grupos.add("MX-SCOPE-B3");
//		log.info("Buscara los formatos del grupo: MX-SCOPE-B3");
//		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));
//
//	}

	@GetMapping(value = "/api/perfilamiento")
	public ResponseEntity<List<GruposNegociosFormatosModel>> getPerfil() {
		List<String> grupos = new ArrayList<String>();
		grupos.add("MX-SCOPE-B3");
		log.info("Buscara los formatos del grupo: MX-SCOPE-B3");
		return ResponseEntity.ok().body(gruposService.findByDesc(grupos));

	}
}

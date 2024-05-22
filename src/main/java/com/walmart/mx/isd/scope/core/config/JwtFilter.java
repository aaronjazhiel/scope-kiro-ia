package com.walmart.mx.isd.scope.core.config;

import com.nimbusds.jose.util.StandardCharset;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Base64;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
@Slf4j
public class JwtFilter implements Filter {

    @Autowired
    JwtUtil jwtUtil;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        try{

            HttpServletResponse res = (HttpServletResponse) response;
            HttpServletRequest req = (HttpServletRequest) request;

            String path = req.getRequestURI();
            if (!path.startsWith("/api")) {
                // Si la solicitud no comienza con /api, continuar sin validar  usuario, expire
                chain.doFilter(request, response);
                return;
            }
            res.setHeader("Access-Control-Allow-Origin", "*");
            res.setHeader("Access-Control-Allow-Methods", req.getHeader("Access-Control-Request-Method"));
            res.setHeader("Access-Control-Allow-Headers", req.getHeader("Access-Control-Request-Headers"));

            String token = req.getHeader("token");
            String expire = req.getHeader("expire");
            String user = req.getHeader("user");

            if (token==null || token.isEmpty()||expire==null||expire.isEmpty()||user==null||user.isEmpty()) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            byte [] expireBytes = Base64.getDecoder().decode(expire);
            String expireAt = new String (expireBytes, StandardCharset.UTF_8);

            if (!jwtUtil.validateToken(token, expireAt, user)) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            chain.doFilter(request, response);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

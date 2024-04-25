package com.walmart.mx.isd.scope.core.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.walmart.mx.isd.scope.core.model.ScUsuarios;
import com.walmart.mx.isd.scope.core.repositories.UsuariosRepository;
import com.walmart.mx.isd.scope.core.services.UsuariosService;

@Service
public class UsuariosServiceImpl implements UsuariosService{
	
// Autowired que inyecta las dependecias de la clase usuariosRepository	
	@Autowired
	UsuariosRepository usuariosRepository;
//peticion que trae el usuario solicitado 
	@Override
	public String findByUsuario(String usuario) {
		return usuariosRepository.findbyUsuario(usuario); 
	}
	@Override
	public ScUsuarios loadByUsuario(String usuario) {
		return usuariosRepository.loadbyUsuario(usuario);
	}
	@Override
	public ScUsuarios saveUsuario(ScUsuarios usuarios) {
		return usuariosRepository.save(usuarios);
	}
}

package com.walmart.mx.isd.scope.core.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.walmart.mx.isd.scope.core.repositories.UsuariosRepository;
import com.walmart.mx.isd.scope.core.services.UsuariosService;

@Service
public class UsuariosServiceImpl implements UsuariosService{
	
	
	@Autowired
	UsuariosRepository usuariosRepository;

	@Override
	public String findByUsuario(String usuario) {
		return usuariosRepository.findbyUsuario(usuario); 
	}
	
}

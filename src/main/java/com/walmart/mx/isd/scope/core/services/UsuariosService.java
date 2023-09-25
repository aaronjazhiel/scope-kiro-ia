package com.walmart.mx.isd.scope.core.services;

// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Usuarios
public interface UsuariosService {
	
	public String findByUsuario(String usuario);

}

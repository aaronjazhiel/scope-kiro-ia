package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.model.ScUsuarios;
import com.walmart.mx.isd.scope.core.response.GenericResponse;

// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Usuarios
public interface UsuariosService{
	
	public String findByUsuario(String usuario);
	
	public ScUsuarios loadByUsuario(String usuario);
	
	public ScUsuarios saveUsuario(ScUsuarios usuarios);

	GenericResponse<UserInfoResponse> getUserInfoSso(String bearerToken);
}

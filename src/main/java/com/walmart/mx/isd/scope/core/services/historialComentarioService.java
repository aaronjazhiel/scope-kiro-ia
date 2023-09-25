package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla historial Comentarios
public interface historialComentarioService {
	
	public ScHistorialComentario guardarComentario (ScHistorialComentario scHistorialComentario);
	public List<ScHistorialComentario> findByOrderWithComments(Long idOrder);

}

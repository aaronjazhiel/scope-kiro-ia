package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;

public interface historialComentarioService {
	
	public ScHistorialComentario guardarComentario (ScHistorialComentario scHistorialComentario);
	public List<ScHistorialComentario> findByOrderWithComments(Long idOrder);

}

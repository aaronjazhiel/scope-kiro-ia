package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import com.walmart.mx.isd.scope.core.repositories.HistorialComentarioRepository;
import com.walmart.mx.isd.scope.core.services.historialComentarioService;

@Service
public class HistorialComentarioServiceImpl implements historialComentarioService{
	
	@Autowired
	HistorialComentarioRepository historialComentarioRepository;
	
	@Override
	public ScHistorialComentario guardarComentario(ScHistorialComentario scHistorialComentario) {
		return historialComentarioRepository.save(scHistorialComentario);
	}

	@Override
	public List<ScHistorialComentario> findByOrderWithComments(Long idOrder) {
		return historialComentarioRepository.findByIdOrder(idOrder);
	}

}

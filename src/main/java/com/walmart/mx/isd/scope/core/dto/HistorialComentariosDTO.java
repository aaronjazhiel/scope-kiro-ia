package com.walmart.mx.isd.scope.core.dto;

import java.util.Date;


import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;

import lombok.Data;

public @Data class HistorialComentariosDTO {
	
	private Integer idHistorial;
	private Long idOrder;
	private Date fechaComentario;
	private String comentario;
	private String usuario;
	
	public HistorialComentariosDTO (ScHistorialComentario scHistorialComentario) {
		super ();
		this.idHistorial = scHistorialComentario.getIdHistorial();
		this.idOrder = scHistorialComentario.getIdOrder().getIdOrder();
		this.fechaComentario = scHistorialComentario.getFechaComentario();
		this.comentario = scHistorialComentario.getComentario();
		this.usuario = scHistorialComentario.getUsuario();
	}

}

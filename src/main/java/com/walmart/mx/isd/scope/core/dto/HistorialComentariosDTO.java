package com.walmart.mx.isd.scope.core.dto;

import java.util.Date;

//Dto encargado de transportar los datos de la tabla HistorialComentariosDTO
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;

import lombok.Data;
//este codigo se encarga de traer el Id de Hostorial, fecha del comentario, comentario y el usuario que comento
public @Data class HistorialComentariosDTO {
	
	private Integer idHistorial;
	private Date fechaComentario;
	private String comentario;
	private String usuario;
// codigo que se encarga de  imprimir el Comentario de aprobadores
	public HistorialComentariosDTO (ScHistorialComentario scHistorialComentario) {
		super ();
		this.idHistorial = scHistorialComentario.getIdHistorial();
		this.fechaComentario = scHistorialComentario.getFechaComentario();
		this.comentario = scHistorialComentario.getComentario();
		this.usuario = scHistorialComentario.getUsuario();
	}

}

package com.walmart.mx.isd.scope.core.dto;

import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import lombok.Data;

import java.text.SimpleDateFormat;
//este codigo se encarga de traer el Id de Hostorial, fecha del comentario, comentario y el usuario que comento
public @Data class HistorialComentariosDTO {

	private Integer idHistorial;
	private String fechaComentario;
	private String comentario;
	private String usuario;
	private String tipoSolicitud;
	private String perfilValidacion;
	// codigo que se encarga de  imprimir el Comentario de aprobadores
	public HistorialComentariosDTO (ScHistorialComentario scHistorialComentario) {
		super ();
		this.idHistorial = scHistorialComentario.getIdHistorial();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/YYYY - HH:mm:ss");
		this.fechaComentario =  dateFormat.format(scHistorialComentario.getFechaComentario());
		this.comentario = scHistorialComentario.getComentario();
		this.usuario = scHistorialComentario.getUsuario();
		this.tipoSolicitud=scHistorialComentario.getTipoSolicitud();
		this.perfilValidacion= scHistorialComentario.getPerfilValidacion();
	}

}

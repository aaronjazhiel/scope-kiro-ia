package com.walmart.mx.isd.scope.core.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
// Model encargado de representar los campos de la tabla SC_HistorialComentario en la base de datos
@Entity
@Table(name = "SC_HISTORIAL_COMENTARIO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScHistorialComentario implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 647453813315679577L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_HISTORIAL")
	private Integer idHistorial;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_LAYOUTS", referencedColumnName = "ID_LAYOUTS")
	@JsonBackReference
	private LayoutsModel idLayout;
	
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "dd/MM/YYYY - HH:mm:ss")
	@Column(name = "FECHA_COMENTARIO")
	private Date fechaComentario;
	
	@Column(name = "COMENTARIOS")
	private String comentario;
	
	@Column(name = "USUARIO")
	private String usuario;


	@Column(name = "TIPO_SOLICITUD")
	private String tipoSolicitud;

	@Column(name = "PERFIL_VALIDACION")
	private String perfilValidacion;


	
}

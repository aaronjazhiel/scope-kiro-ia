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
// Model encargado de representar los campos de la tabla SC_Layouts en la base de datos
@Entity
@Table(name = "SC_LAYOUTS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LayoutsModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3847964287978550411L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_LAYOUTS")
	private Integer idLayouts;
	
	@Column(name = "ID_PROTOTIPO")
	private Integer idPrototipo;
	
	@Column(name = "LAYOUT_CAD")
	private String layoutCad;
	
	@Column(name = "LAYOUT_PDF")
	private String layoutPdf;
	
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "dd/MM/YYYY - hh:mm:ss")
	@Column(name = "FECHA_CARGA")
	private Date fechaCarga;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_ESTATUS", referencedColumnName = "ID_ESTATUS")
	@JsonBackReference
	private EstatusModel idEstatus;
	
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "dd/MM/YYYY - hh:mm:ss")
	@Column(name = "ULTIMA_MODIFICACION")
	private Date UltimaModificacion;
	
	@Column(name = "COMENTARIOS")
	private String comentarios;
	
	@Column(name = "FLUJO_APROBACION")
	private String flujoAprobacion;
	
	@Column(name = "ESTADO_APROBACION")
	private String estadoAprobacion;
	
	@Column(name = "RECHAZO")
	private String rechazo;
	
	@Column(name = "DESC_ESTATUS", insertable = false, updatable = false)
	private String descEstatus;
	
	@Column(name = "TIPO_SOLICITUD", insertable = false, updatable = false)
	private String tipoSolicitud;
	
}

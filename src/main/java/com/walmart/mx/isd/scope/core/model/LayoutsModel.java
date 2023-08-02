package com.walmart.mx.isd.scope.core.model;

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

import lombok.Data;

@Entity
@Table(name = "SC_LAYOUTS")
@Data
public class LayoutsModel {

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
	@JoinColumn(name = "ID_ESTATUS", referencedColumnName = "ID_ESTATUS" )
	@JsonBackReference
	private EstatusModel idEstatus;
	
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "dd/MM/YYYY - hh:mm:ss")
	@Column(name = "ULTIMA_MODIFICACION")
	private Date UltimaModificacion;
	
	@Column(name = "COMENTARIOS")
	private String comentarios;
}

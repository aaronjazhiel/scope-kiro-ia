package com.walmart.mx.isd.scope.core.model;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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
	
	@Column(name = "FECHA_CARGA")
	private Date fechaCarga;
	
	@Column(name = "ID_ESTATUS")
	private Integer idEstatus;
	
	@Column(name = "ULTIMA_MODIFICACION")
	private Date UltimaModificacion;
	
	@Column(name = "COMENTARIOS")
	private String comentarios;

	
	/////////////////////////////// REVISAR
	@ManyToOne
	@MapsId("idPrototipo")
	@JoinColumn(name = "ID_PROTOTIPO" ,referencedColumnName = "ID_PROTOTIPO" , insertable = false, updatable = false)
	private PrototipoModelo prototipo;
	
	
	@ManyToOne
	@MapsId("idEstatus")
	@JoinColumn(name = "ID_ESTATUS", referencedColumnName = "ID_ESTATUS" , insertable = false, updatable = false)
	private EstatusModel estatus;

}

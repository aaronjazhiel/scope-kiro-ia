package com.walmart.mx.isd.scope.core.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
//// Model encargado de representar los campos de la tabla SC_GruposNegociosFormatosModel en la base de datos
@Entity
@Table(name = "SC_NEGOCIOS_GRUPOS")
public @Data class GruposNegociosFormatosModel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4516534633998626141L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_FORMATO")
	private Long idFormato;
	@Column(name = "DESC_GRUPO")
	private String descGrupo;
	@Column(name = "DESC_NEGOCIO")
	private String descNegocio;
	@Column(name = "DESC_FORMATO")
	private String descFormato;

}

package com.walmart.mx.isd.scope.core.model;


import javax.persistence.*;

import lombok.Data;
// Model encargado de representar los campos de la tabla SC_Prototipos en la base de datos
@Entity
@Table(name = "SC_PROTOTIPOS")
@Data
public class PrototipoModelo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PROTOTIPO")
	private long idPrototipo;

	@Column(name = "DESC_PROTOTIPO")
	private String descPrototipo;

	@Column(name = "ID_FORMATO")
	private long idFormato;

	@OneToOne
	@JoinColumn(name = "ID_FORMATO", referencedColumnName = "ID_FORMATO ", insertable = false, updatable = false)
	private FormatoNegocioModel FormatoNegocioModel;

	@Column(name = "ESTATUS")
	private Integer estatus;

}
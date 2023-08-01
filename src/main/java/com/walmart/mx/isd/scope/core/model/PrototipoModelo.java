package com.walmart.mx.isd.scope.core.model;

import java.util.List;

import javax.persistence.*;

import lombok.Data;

@Entity
@Table(name = "SC_PROTOTIPOS")
@Data
public class PrototipoModelo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PROTOTIPO")
	private long idPrototipo;
	@Column(name = "ID_FORMATO")
	private long idFormato;
	@Column(name = "DESC_PROTOTIPO")
	private String descPrototipo;
	
	///////////////////////////////////REVISAR
	@OneToMany(mappedBy = "prototipo")
	private List<LayoutsModel> layouts;

}
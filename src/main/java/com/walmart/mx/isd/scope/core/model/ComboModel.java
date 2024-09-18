package com.walmart.mx.isd.scope.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "SC_COMBOS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComboModel implements Serializable{

	private static final long serialVersionUID = -5250425050667753218L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_COMBO")
	private Integer idCombo;

	@Column(name = "NOMBRE_COMBO")
	private String nombreCombo;

	@Column(name = "ID_FORMATO_NEGOCIO")
	private Integer idFormatoNegocio;

	@Column(name = "ESTATUS")
	private Integer estatus;


}
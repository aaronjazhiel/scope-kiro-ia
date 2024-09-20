package com.walmart.mx.isd.scope.core.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "SC_COMBO_NEGOCIO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComboNegocioModel implements Serializable{

	private static final long serialVersionUID = -5250425050667753218L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_COMBO_FORMATO")
	private Integer idComboFormato;

	@Column(name = "ID_COMBO")
	private Integer idCombo;

	@Column(name = "ID_FORMATO_NEGOCIO")
	private Integer idformatoNegocio;

	@Column(name = "ESTATUS")
	private Integer estatus;

	@ManyToOne
	@JoinColumn(name = "ID_COMBO", insertable = false, updatable = false)
	@JsonBackReference  // Esta anotación evita la re
	private ComboModel comboModel;

}
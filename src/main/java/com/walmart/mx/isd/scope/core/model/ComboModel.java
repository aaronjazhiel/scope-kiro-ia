package com.walmart.mx.isd.scope.core.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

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

	@Column(name = "ESTATUS")
	private Integer estatus;

	@OneToMany(mappedBy = "comboModel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonManagedReference  // Esta anotación es importante para evitar el ciclo
	private List<ComboEquipoModel> comboEquipoModels= new ArrayList<>();


	@OneToMany(mappedBy = "comboModel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonManagedReference  // Esta anotación es importante para evitar el ciclo
	private List<ComboNegocioModel> comboNegocioModel= new ArrayList<>();


}
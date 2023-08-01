package com.walmart.mx.isd.scope.core.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "SC_ESTATUS")
@Data
public class EstatusModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ESTATUS")
	private long idEstatus;
	
	@Column(name = "DESC_ESTATUS")
	private long descEstatus;
	
	/////////////////////////////////////////////////////////
	
	@OneToMany(mappedBy = "estatus")
	private List<LayoutsModel> layouts;
	
}

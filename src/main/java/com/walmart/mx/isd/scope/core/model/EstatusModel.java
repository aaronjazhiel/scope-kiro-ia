package com.walmart.mx.isd.scope.core.model;


import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SC_ESTATUS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EstatusModel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5250425050667753218L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ESTATUS")
	private Long idEstatus;
	
	@Column(name = "DESC_ESTATUS")
	private String descEstatus;
	
	public EstatusModel(long idEstatus) {
		super();
		this.idEstatus = idEstatus;
	}
	
}

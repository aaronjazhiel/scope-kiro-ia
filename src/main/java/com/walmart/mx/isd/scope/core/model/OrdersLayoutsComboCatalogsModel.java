package com.walmart.mx.isd.scope.core.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.io.Serializable;

// Model encargado de representar los campos de la tabla SC_OrdersLayoutsCatalogs en la base de datos
@Entity
@Table(name = "SC_ORDER_LAYOUTS_COMBO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdersLayoutsComboCatalogsModel implements Serializable {

	private static final long serialVersionUID = 6467342122011806133L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ORDER_COMBO")
	private Long idOrderCombo;

	@Column(name = "ID_LAYOUTS")
	private Long idLayouts;

	@Column(name = "ID_COMBO")
	private Integer idCombo;

	@Column(name = "CANTIDAD")
	private Integer cantidad;
}

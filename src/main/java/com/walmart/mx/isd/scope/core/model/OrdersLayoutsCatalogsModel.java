package com.walmart.mx.isd.scope.core.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
// Model encargado de representar los campos de la tabla SC_OrdersLayoutsCatalogs en la base de datos
@Entity
@Table(name = "SC_ORDERS_LAYOUTS_CATALOGS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdersLayoutsCatalogsModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6467342122011806133L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_ORDER")
	private Long idOrder;

	@Column(name = "ID_LAYOUTS")
	private Long idLayouts;

	@Column(name = "ID_CATALOGO")
	private Long idCatalogo;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_ESTATUS", referencedColumnName = "ID_ESTATUS")
	@JsonBackReference
	private EstatusModel idEstatus;

	@Column(name = "CANTIDAD_DISPOSITIVOS")
	private String cantidadDispositivos;

	@Column(name = "ESTATUS")
	private Integer estatus;

	@Column(name = "ID_ORDER_COMBO")
	private Integer idOrderCombo;
}

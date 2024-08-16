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
@Table(name = "SC_TIPOS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tipos implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_TIPO")
	private int id;
	@Column(name = "NOMBRE")
	private String nombre;
	@Column(name = "ESTATUS")
	private Integer estatus;
}

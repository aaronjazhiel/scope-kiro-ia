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

// Model encargado de representar los campos de la tabla SC_EstatusModel en la base de datos
@Entity
@Table(name = "SC_TIPO_PROTOTIPO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewTipoPrototipoModel implements Serializable{


	@Id
	@Column(name = "ID_TIPO")
	private Integer idTipo;

	@Column(name = "ID_PROTOTIPO")
	private Integer idPrototipo;

	@Column(name = "NOMBRE")
	private String nombre;
	
}

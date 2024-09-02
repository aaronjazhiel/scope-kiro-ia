package com.walmart.mx.isd.scope.core.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.lang.Nullable;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
// Model encargado de representar los campos de la tabla SC_Catalogos en la base de datos
@Entity
@Table(name = "SC_CATALOGOS")
@Data
public class ScCatalogosModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_CATALOGO")
	private Long idCatalogo;	
	
	@Column(name = "ID_PROTOTIPO")
	private long idPrototipo;
	
	@Column(name = "EQUIPO") 
	private String equipo;
	
	@Column(name = "TIPO")
	private String tipo;

	@Column(name = "UBICACION")
	private String ubicacion;

	@Column(name = "IMAGEN_CONFIGURACION") 
	private String imagenConfiguracion;

	@Column(name = "OPCION") 
	private String opcion;

	@Column(name = "MODELO_NUMERO_PARTE") 
	private String modeloNumeroParte;

	@Column(name = "RESPONSABLE_TI") 
	private String responsableIt;

	@Column(name = "PROVEEDOR") 
	private String proveedor;

	@Column(name = "DESCRIPCION") 
	private String descripcion;

	@Column(name = "ESTATUS")
	private String estatus;

	@Column(name = "CANTIDAD_DISPOSITIVO")
	private long cantidadDispositivo;
	
	@Nullable
	@Column(name = "ULTIMA_MODIFICACION")
	@JsonFormat(pattern = "dd/MM/YYYY - HH:mm:ss")
	private Date ultimaModificacion;
	
	@Column(name = "ID_ORDER", insertable = false, updatable = false)
	private Long idOrder;
}

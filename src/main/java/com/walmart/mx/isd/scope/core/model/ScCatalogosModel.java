package com.walmart.mx.isd.scope.core.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.lang.Nullable;

import lombok.Data;

@Entity
@Table(name = "SC_CATALOGOS")
@Data
public class ScCatalogosModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_CATALOGO")
	private long idCatalogo;	
	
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

	@Column(name = "CANTIDAD_DISPOSITIVO")
	private long cantidadDispositivo;
	
	@Nullable
	@Column(name = "ULTIMA_MODIFICACION")
	private Date ultimaModificacion;

}

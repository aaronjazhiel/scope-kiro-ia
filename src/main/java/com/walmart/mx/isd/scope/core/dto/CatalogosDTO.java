package com.walmart.mx.isd.scope.core.dto;

import java.util.Date;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;

import lombok.Data;
//Dto encargado de transportar los datos de la tabla Catalogos

public @Data class CatalogosDTO {
	

	private Long idCatalogo;	
	private Long idPrototipo;	
	private String equipo;
	private String tipo;
	private String ubicacion;
	private String imagenConfiguracion;
	private String opcion;
	private String modeloNumeroParte;
	private String responsableIt;
	private String proveedor;
	private String descripcion;
	private Long cantidadDispositivo;
	private Date ultimaModificacion;
	private Integer estatus;


	public CatalogosDTO (ScCatalogosModel scCatalogosModel){
		super();
		this.idCatalogo = scCatalogosModel.getIdCatalogo();
		this.idPrototipo = scCatalogosModel.getIdPrototipo();
		this.equipo = scCatalogosModel.getEquipo();
		this.tipo = scCatalogosModel.getTipo();
		this.ubicacion = scCatalogosModel.getUbicacion();
		this.imagenConfiguracion = scCatalogosModel.getImagenConfiguracion();
		this.opcion = scCatalogosModel.getOpcion();
		this.modeloNumeroParte = scCatalogosModel.getModeloNumeroParte();
		this.responsableIt = scCatalogosModel.getResponsableIt();
		this.proveedor = scCatalogosModel.getProveedor();
		this.descripcion = scCatalogosModel.getDescripcion();
		this.cantidadDispositivo = scCatalogosModel.getCantidadDispositivo();
		this.ultimaModificacion = scCatalogosModel.getUltimaModificacion();
		this.estatus= Integer.valueOf(scCatalogosModel.getEstatus());
	}
}

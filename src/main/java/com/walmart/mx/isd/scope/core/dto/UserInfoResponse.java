package com.walmart.mx.isd.scope.core.dto;

import java.io.Serializable;
import java.util.List;

import com.walmart.mx.isd.scope.core.model.GruposNegociosFormatosModel;

import lombok.Data;


public @Data class UserInfoResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8122194171916869678L;
	
	private String nombre;
	private List<String> grupoAD;
	private boolean usuarioValido;
	private List<GruposNegociosFormatosModel> formatosModel;
	
	
	public UserInfoResponse (){}
	
	public UserInfoResponse (String nombre, List<String> grupoAD, boolean usuarioValido, List<GruposNegociosFormatosModel> formatosModel){
		super();
		this.nombre = nombre;
		this.grupoAD = grupoAD;
		this.usuarioValido = usuarioValido;
		this.formatosModel = formatosModel;
	}
}

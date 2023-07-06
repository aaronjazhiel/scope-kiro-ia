package com.walmart.mx.isd.scope.core.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

public @Data class UserInfoResponse implements Serializable {
	
	/**
	 * 
	 */
	@JsonIgnore
	private static final long serialVersionUID = 5758794359308042691L;
	
	private String mail;
	
	
}

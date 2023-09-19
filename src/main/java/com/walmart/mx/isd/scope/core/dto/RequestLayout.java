package com.walmart.mx.isd.scope.core.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RequestLayout {
	
	private Long idLayouts;
	private String prototipo; 
	@JsonProperty(required = true)
	private List<MultipartFile> descripcion;
}

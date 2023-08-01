package com.walmart.mx.isd.scope.core.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class RequestLayout {

	private String prototipo; 
	
	private List<MultipartFile> descripcion;
}

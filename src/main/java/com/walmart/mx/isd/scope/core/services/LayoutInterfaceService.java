package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;

public interface LayoutInterfaceService {

	public void guardarLayouts(LayoutsModel layouts); 
	
	public List<LayoutsModel> obtenerLayouts(long idFormato);
	public LayoutsModel getLayout(Integer idLayout);
	public LayoutsModel updateLayout(LayoutsModel layoutsModel);
	
}

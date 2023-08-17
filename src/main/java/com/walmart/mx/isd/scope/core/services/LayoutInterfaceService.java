package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.walmart.mx.isd.scope.core.model.LayoutsModel;

public interface LayoutInterfaceService {

	public void guardarLayouts(LayoutsModel layouts);

	public void blobPrototipos(MultipartFile prototipos);

	public List<LayoutsModel> obtenerLayouts(long idFormato);

	public LayoutsModel getLayout(Integer idLayout);

	public LayoutsModel updateLayout(LayoutsModel layoutsModel);

	public List<LayoutsModel> LayoutsEstatusAprobaciones();

}

package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.AprobarFaseRequest;
import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.RequestLayout;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.SolicitudProjection;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla Layout
public interface LayoutInterfaceService {

	public void guardarLayouts(LayoutsModel layouts);
	public void blobPrototipos(MultipartFile prototipos);
	//funcion generica para devolver los models
	GenericResponse<Page<SolicitudProjection>> getSolicitudes(String grupo, Integer idFormato, Integer idEstatus, String descSolicitud, PageParams pageParams, String uuid);
	GenericResponse<Boolean> aprobarFaseSolicitud(AprobarFaseRequest request, String uuid,String token);
	public Page<LayoutsModel>  obtenerLayouts(LayoutsRequest repositoryRequest, PageParams pageParams, String idOperation);
	public LayoutsModel getLayout(Integer idLayout );
	public LayoutsModel updateLayout(LayoutsModel layoutsModel);
	public String findEstatusSolicitud(long idLayout);
	public ByteArrayInputStream descargarFicha(String nombre) throws IOException;
	public Page<LayoutsModel> getSolicitudesAprobadores( PageParams pageParams,String idOperation);
	public List<LayoutsModel> LayoutsEstatusAprobaciones();
	public List<LayoutsModel> getSolicitudesCompras();
	public List<LayoutsModel> getSolicitudesAprobadoresCatalogos();

	public GenericResponse<Boolean> guardarArchvos(RequestLayout request,String uuid,String token);
}

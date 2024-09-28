package com.walmart.mx.isd.scope.core.services;

import java.util.List;

import com.walmart.mx.isd.scope.core.dto.ComboLayoutsCabeceraDto;
import com.walmart.mx.isd.scope.core.dto.DependenciasRequest;
import com.walmart.mx.isd.scope.core.dto.OrdersLayoutsDTO;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposPrincipalModel;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposSecundarioModel;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.impl.ComboCabeceraRequest;
import org.springframework.data.domain.Page;

// clase que actua como intermediario entre el repository y el controlador, en este caso con las
// peticiones a la tabla catalogos
public interface CatalogosService {
	
	public List<ScCatalogosModel> guardarCatalogo(List<ScCatalogosModel> scCatalogosModels);
	public ScCatalogosModel guardarCatalogo(ScCatalogosModel scCatalogosModels);
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo);
	public List<ScCatalogosModel> findOrderCatalogs(Long idLayout);
	public List<ScCatalogosModel> findOrderCatalogsPlataformas(Long idLayout);
	public List<ScCatalogosModel> findOrderCatalogsGuiasMecanicas(Long idLayout);
	public List<ScCatalogosModel> findOrderCatalogsTelecomunicaciones(Long idLayout);
	GenericResponse<Boolean> saveOrderCatalogs(OrdersLayoutsDTO ordersLayoutsDTO);

	public GenericResponse<Page<ViewscEquiposPrincipalModel>> getCatalogoPrincipal(String equipo, Integer idPrototipo, PageParams pageParams);

	GenericResponse<Page<ViewscEquiposSecundarioModel>> getCatalogoSecundario(Integer idCatalogo, Integer idPrototipo, PageParams pageParams);

	public GenericResponse<Boolean> modificarDependencias(DependenciasRequest request);

	 GenericResponse<Boolean> saveOrderComboCatalogs(ComboCabeceraRequest request);

	 GenericResponse<Page<ComboLayoutsCabeceraDto>> getOrderComboCatalogs(Integer idLayouts,String grupo,PageParams pageParams);
}

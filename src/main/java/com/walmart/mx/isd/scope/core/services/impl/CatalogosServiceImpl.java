package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.dto.ComboLayoutsCabeceraDto;
import com.walmart.mx.isd.scope.core.dto.ComboLayoutsDetalleDto;
import com.walmart.mx.isd.scope.core.dto.DependenciasRequest;
import com.walmart.mx.isd.scope.core.dto.Order;
import com.walmart.mx.isd.scope.core.dto.OrdersLayoutsDTO;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.ProcesoRequest;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.ComboCabecera;
import com.walmart.mx.isd.scope.core.model.ComboEquipoModel;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsCatalogsModel;
import com.walmart.mx.isd.scope.core.model.OrdersLayoutsComboCatalogsModel;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.model.SolicitudProjection;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposPrincipalModel;
import com.walmart.mx.isd.scope.core.model.ViewscEquiposSecundarioModel;
import com.walmart.mx.isd.scope.core.repositories.CatalogosAdministracionRepository;
import com.walmart.mx.isd.scope.core.repositories.CatalogosRepository;
import com.walmart.mx.isd.scope.core.repositories.ComboEquipoRepository;
import com.walmart.mx.isd.scope.core.repositories.ComboRepository;
import com.walmart.mx.isd.scope.core.repositories.DevicesByComboInScope;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsComboCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.SolicitudesRepository;
import com.walmart.mx.isd.scope.core.repositories.ViewScEquiposPrincipalRepository;
import com.walmart.mx.isd.scope.core.repositories.ViewScEquiposSecundarioRepository;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.CatalogosService;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CatalogosServiceImpl implements CatalogosService{

	private final CatalogosAdministracionRepository catalogosAdministracionRepository;
	private final CatalogosRepository catalogosRepository;
	private final OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;
	private final EstatusService estatusService;
	private final SolicitudesRepository solicitudesRepository;
	private final JpaLayoutRepository jpaLayoutRepository;
	private final ViewScEquiposPrincipalRepository viewScEquiposPrincipalRepository;
	private final ViewScEquiposSecundarioRepository viewScEquiposSecundarioRepository;
	private final Utileria utileria;
	private final OrdersLayoutsComboCatalogsRepository ordersLayoutsComboCatalogsRepository;
	private final ComboEquipoRepository comboEquipoRepository;
	private final ComboRepository comboRepository;


	public CatalogosServiceImpl(CatalogosAdministracionRepository catalogosAdministracionRepository, CatalogosRepository catalogosRepository, OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository, EstatusService estatusService, SolicitudesRepository solicitudesRepository, JpaLayoutRepository jpaLayoutRepository, ViewScEquiposPrincipalRepository viewScEquiposPrincipalRepository, ViewScEquiposSecundarioRepository viewScEquiposSecundarioRepository, Utileria utileria, OrdersLayoutsComboCatalogsRepository ordersLayoutsComboCatalogsRepository, ComboEquipoRepository comboEquipoRepository, ComboRepository comboRepository) {
		this.catalogosAdministracionRepository = catalogosAdministracionRepository;
		this.catalogosRepository = catalogosRepository;
		this.ordersLayoutsCatalogsRepository = ordersLayoutsCatalogsRepository;
		this.estatusService = estatusService;
		this.solicitudesRepository = solicitudesRepository;


		this.jpaLayoutRepository = jpaLayoutRepository;
		this.viewScEquiposPrincipalRepository = viewScEquiposPrincipalRepository;
		this.viewScEquiposSecundarioRepository = viewScEquiposSecundarioRepository;
		this.utileria = utileria;
		this.ordersLayoutsComboCatalogsRepository = ordersLayoutsComboCatalogsRepository;
		this.comboEquipoRepository = comboEquipoRepository;
		this.comboRepository = comboRepository;
	}

	@Transactional
	@Override
	public List<ScCatalogosModel> guardarCatalogo(List<ScCatalogosModel> scCatalogosModels) {
		return catalogosRepository.saveAll(scCatalogosModels);

	}

	@Override
	public List<ScCatalogosModel> findByIdPrototipo(Long idPrototipo) {
		return catalogosRepository.findByIdPrototipo(idPrototipo);
	}

	@Transactional
	@Override
	public ScCatalogosModel guardarCatalogo(ScCatalogosModel scCatalogosModels) {
		return catalogosRepository.save(scCatalogosModels);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogs(Long idLayout) {
		return catalogosRepository.findOrderCatalogs(idLayout);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogsPlataformas(Long idLayout) {
		return catalogosRepository.findOrderCatalogsPlataformas(idLayout);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogsGuiasMecanicas(Long idLayout) {
		return catalogosRepository.findOrderCatalogsGuiasMecanicas(idLayout);
	}

	@Override
	public List<ScCatalogosModel> findOrderCatalogsTelecomunicaciones(Long idLayout) {
		return catalogosRepository.findOrderCatalogsTelecomunaciones(idLayout);
	}

	@Override
	public GenericResponse<Boolean> saveOrderCatalogs(OrdersLayoutsDTO ordersLayoutsDTO) {
		GenericResponse<Boolean> responseService = new GenericResponse<>();
		OrdersLayoutsCatalogsModel ordersLayouts;
		try{
			if (ordersLayoutsDTO.getOrders() != null) {
				Integer totalEquipo;

				SolicitudProjection valor = solicitudesRepository.findByIdLayouts(ordersLayoutsDTO.getOrders().get(0).getIdLayouts());
				totalEquipo= Integer.valueOf(valor.getTotalEquipos());
				String rechazo = valor.getRechazo();

				if ((rechazo==null || rechazo.isEmpty())&&totalEquipo>0){
					log.error("Este scope ya cuenta con equipos registrados previamente id :{}",ordersLayoutsDTO.getOrders().get(0).getIdLayouts());
					throw  new BusinessException("Este scope ya cuenta con equipos registrados previamente "+ordersLayoutsDTO.getOrders().get(0).getIdLayouts());
				}

				//validar Que todos los valores de cantidades dean mayores a 1
				ordersLayoutsCatalogsRepository.updateDesactivacionByIdLayout(ordersLayoutsDTO.getOrders().get(0).getIdLayouts(),1);

				for (Order elt : ordersLayoutsDTO.getOrders()) {
					ordersLayouts = ordersLayoutsCatalogsRepository.findByIdLayoutsAndIdCatalogo(elt.getIdLayouts(), elt.getIdCatalogo());

					if (ordersLayouts == null) {
						ordersLayouts = new OrdersLayoutsCatalogsModel();
					}else{
						log.info("elt.getIdLayouts():{}",elt.getIdLayouts());
						jpaLayoutRepository.estatusPendienteAprobacion(elt.getIdLayouts());
					}

					ordersLayouts.setIdLayouts(elt.getIdLayouts());
					ordersLayouts.setIdCatalogo(elt.getIdCatalogo());
					ordersLayouts.setIdEstatus(estatusService.findByIdEstatus(0).get());
					ordersLayouts.setCantidadDispositivos(elt.getCantidadDispositivos());
					ordersLayouts.setEstatus(0);
					ordersLayoutsCatalogsRepository.save(ordersLayouts);

				}
				responseService.setCode(0);
				responseService.setMessage("OK");
				responseService.setResult(true);

			} else {
				log.error("no se puede crear la solicitud Falta de informacion");
				responseService.setCode(-1);
				responseService.setMessage("no se puede crear la solicitud Falta de informacion");
				responseService.setResult(false);
			}
		}catch (Exception e){
			log.error(e.getMessage());
			responseService.setCode(-1);
			responseService.setMessage(e.getMessage());
		}
		return  responseService;
	}

	@Override
	public GenericResponse<Page<ViewscEquiposPrincipalModel>> getCatalogoPrincipal(String descCatalogo, Integer idPrototipo, PageParams pageParams) {
		GenericResponse<Page<ViewscEquiposPrincipalModel>> responseService =new GenericResponse<Page<ViewscEquiposPrincipalModel>>();
		try{
			if (idPrototipo ==null){
				throw  new BusinessException("idPrototipo es obligatorio");
			}
			pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idCatalogo");
			Pageable page = utileria.getPage(pageParams);
			Page<ViewscEquiposPrincipalModel> response =
					viewScEquiposPrincipalRepository.findAllByIdCatalogoLikeOrEquipoAndIdPrototipo(descCatalogo,idPrototipo, page);
			viewScEquiposPrincipalRepository.flush();

			responseService.setCode(0);
			responseService.setMessage("OK");
			responseService.setResult(response);

		}catch (Exception e){
			responseService.setCode(-1);
			responseService.setMessage(e.getMessage());
		}
		return responseService;
	}

	@Override
	public GenericResponse<Page<ViewscEquiposSecundarioModel>> getCatalogoSecundario(Integer idCatalogo, Integer idPrototipo, PageParams pageParams) {
		GenericResponse<Page<ViewscEquiposSecundarioModel>> responseService =new GenericResponse<Page<ViewscEquiposSecundarioModel>>();
		try{
			if (idPrototipo ==null || idCatalogo ==null){
				throw  new BusinessException("los ids no pueden ser null");
			}
			pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"idCatalogo");
			Pageable page = utileria.getPage(pageParams);

			Page<ViewscEquiposSecundarioModel> response = viewScEquiposSecundarioRepository.findAllByCatalogSecundario(idCatalogo, idPrototipo,page);
			viewScEquiposSecundarioRepository.flush();

			responseService.setCode(0);
			responseService.setMessage("OK");
			responseService.setResult(response);

		}catch (Exception e){
			responseService.setCode(-1);
			responseService.setMessage(e.getMessage());

		}
		return responseService;
	}

	@Override
	public GenericResponse<Boolean> modificarDependencias(DependenciasRequest request) {
		GenericResponse<Boolean> response = new GenericResponse<Boolean>();
		try{
			ScCatalogosAdministracionModel responseBd = catalogosAdministracionRepository.findByIdCatalogo(Long.valueOf(request.getIdPrincipal()));
			if (responseBd==null){
				throw new BusinessException("No exite el id Principal proporcionado");
			}
			ScCatalogosAdministracionModel responseBdSecundario = catalogosAdministracionRepository.findByIdCatalogo(Long.valueOf(request.getIdSecundario()));

			if (responseBdSecundario==null){
				throw new BusinessException("No exise el id Secundario proporcionado");
			}
			if (request.getProcesoRequest().equals(ProcesoRequest.ACTIVAR)){
				responseBdSecundario.setIdPrincipal(request.getIdPrincipal());
				catalogosAdministracionRepository.save(responseBdSecundario);
				catalogosAdministracionRepository.flush();

			}else if (request.getProcesoRequest().equals(ProcesoRequest.DESACTIVAR)){
				ScCatalogosAdministracionModel validacion =catalogosAdministracionRepository.findByIdCatalogoAndIdPrincipal(request.getIdSecundario(), request.getIdPrincipal());
				if(validacion==null){
					throw new BusinessException("No exise la relacion   a eliminar");
				}
				validacion.setIdPrincipal(null);
				catalogosAdministracionRepository.save(validacion);
				catalogosAdministracionRepository.flush();
			}else{
				throw new BusinessException("opcion no vatalida:{}"+request.getProcesoRequest().name());

			}
			response.setCode(0);
			response.setMessage("OK");
			response.setResult(true);
		}catch (Exception e){
			response.setCode(-1);
			response.setMessage(e.getMessage());

		}
		return response;
	}

	@Override
	public GenericResponse<Boolean> saveOrderComboCatalogs(ComboCabeceraRequest request) {
		GenericResponse<Boolean>responseService = new  GenericResponse<Boolean>();

		try{
			if (request.getIdLayout()==null ){
				throw  new Exception(" idLayout y idCombo son datos obligatorios ");
			}

			Long idLayout = Long.valueOf(request.getIdLayout());

			SolicitudProjection valor = solicitudesRepository.findByIdLayouts(idLayout);
			Integer totalEquipo = Integer.valueOf(valor.getTotalEquipos());
			String rechazo = valor.getRechazo();

			// Si hay rechazo o ya hay equipos registrados, lanzar excepción inmediatamente
			if ((rechazo == null || rechazo.isEmpty()) && totalEquipo > 0) {
				log.error("Este scope ya cuenta con equipos registrados previamente id: {}", idLayout);
				throw new BusinessException("Este scope ya cuenta con equipos registrados previamente " + idLayout);
			}

			if (rechazo != null && totalEquipo>0) {
				log.info("cambio de estado a pendiente : {}", idLayout);
				jpaLayoutRepository.estatusPendienteAprobacion(idLayout);
			}

			// Validar que todos los valores de cantidades sean mayores a 1 (suponiendo que este método lo hace)
			ordersLayoutsCatalogsRepository.updateDesactivacionByIdLayout(Long.valueOf(request.getIdLayout()), 1);
			Optional<EstatusModel> estatus = estatusService.findByIdEstatus(0);
			if (!estatus.isPresent()) {
				throw new BusinessException("Estatus no encontrado");
			}

			List<OrdersLayoutsCatalogsModel> catalogModels = new ArrayList<>();

			// Recorremos los detalles del request
			for (DetalleRequest elt : request.getDetalleRequestList()) {
				// Intentar encontrar el combo en base al layout y el ID de combo
				OrdersLayoutsComboCatalogsModel result = ordersLayoutsComboCatalogsRepository
						.findByIdLayoutsAndIdCombo(idLayout, elt.getIdCombo());

				// Si no se encuentra, inicializamos uno nuevo
				if (result == null) {
					result = new OrdersLayoutsComboCatalogsModel();
					result.setIdLayouts(idLayout);
					result.setIdCombo(elt.getIdCombo());
					result.setCantidad(elt.getCantidad());
				}

				// Guardamos el modelo de combo actualizado en la base de datos
			OrdersLayoutsComboCatalogsModel orderComboBd = ordersLayoutsComboCatalogsRepository.save(result);

				// Obtenemos los equipos asociados al combo
				for (ComboEquipoModel combo : comboEquipoRepository.findAllByIdComboAndIdPtotipo(orderComboBd.getIdCombo(),valor.getIdPrototipo())) {
					OrdersLayoutsCatalogsModel ordersLayoutsCatalogsModel = new OrdersLayoutsCatalogsModel();
					// Seteamos los valores en el modelo
					ordersLayoutsCatalogsModel.setIdLayouts(idLayout);
					ordersLayoutsCatalogsModel.setIdCatalogo(Long.valueOf(combo.getIdEquipo()));
					ordersLayoutsCatalogsModel.setEstatus(0);
					ordersLayoutsCatalogsModel.setIdEstatus(estatus.get());
					ordersLayoutsCatalogsModel.setCantidadDispositivos(String.valueOf(elt.getCantidad()));
					ordersLayoutsCatalogsModel.setIdOrderCombo(Math.toIntExact(orderComboBd.getIdOrderCombo()));

					// Añadimos el modelo a la lista para el batch insert
					catalogModels.add(ordersLayoutsCatalogsModel);
				}
			}

			// Guardamos todos los modelos en batch
			ordersLayoutsCatalogsRepository.saveAll(catalogModels);

		/*	//



			Integer totalEquipo;
			SolicitudProjection valor = solicitudesRepository.findByIdLayouts(Long.valueOf(request.getIdLayout()));
			totalEquipo= Integer.valueOf(valor.getTotalEquipos());
			String rechazo = valor.getRechazo();

			if ((rechazo==null || rechazo.isEmpty())&&totalEquipo>0){
				log.error("Este scope ya cuenta con equipos registrados previamente id :{}",request.getIdLayout());
				throw  new BusinessException("Este scope ya cuenta con equipos registrados previamente "+request.getIdLayout());
			}

			//validar Que todos los valores de cantidades dean mayores a 1
			ordersLayoutsCatalogsRepository.updateDesactivacionByIdLayout(Long.valueOf(request.getIdLayout()),1);

			for (DetalleRequest elt : request.getDetalleRequestList()) {
				OrdersLayoutsComboCatalogsModel result = ordersLayoutsComboCatalogsRepository.findByIdLayoutsAndIdCombo(Long.valueOf(request.getIdLayout()),elt.getIdCombo());
				if (result==null){
					result = new OrdersLayoutsComboCatalogsModel();
				}
				result.setIdLayouts(Long.valueOf(request.getIdLayout()));
				result.setIdCombo(elt.getIdCombo());
				OrdersLayoutsComboCatalogsModel orderComboBd = ordersLayoutsComboCatalogsRepository.save(result);

				List<ComboEquipoModel> comboDell = comboEquipoRepository.findAllByIdCombo(orderComboBd.getIdCombo());

				comboDell.forEach(combo->{
					OrdersLayoutsCatalogsModel ordersLayoutsCatalogsModel ;
					ordersLayoutsCatalogsModel = new OrdersLayoutsCatalogsModel();
					ordersLayoutsCatalogsModel = ordersLayoutsCatalogsRepository.findByIdLayoutsAndIdCatalogo(request.getIdLayout().longValue(),combo.getIdEquipo().longValue());

					if (ordersLayoutsCatalogsModel == null) {
						ordersLayoutsCatalogsModel = new OrdersLayoutsCatalogsModel();
					}else{
						jpaLayoutRepository.estatusPendienteAprobacion(request.getIdLayout());
					}


					ordersLayoutsCatalogsModel.setIdLayouts(Long.valueOf(request.getIdLayout()));
					ordersLayoutsCatalogsModel.setIdCatalogo(Long.valueOf(combo.getIdEquipo()));
					ordersLayoutsCatalogsModel.setEstatus(0);
				ordersLayoutsCatalogsModel.setIdEstatus(estatusService.findByIdEstatus(0).get());
					ordersLayoutsCatalogsModel.setCantidadDispositivos(String.valueOf(elt.getCantidad()));
				ordersLayoutsCatalogsModel.setIdOrderCombo(Math.toIntExact(orderComboBd.getIdOrderCombo()));
				ordersLayoutsCatalogsRepository.save(ordersLayoutsCatalogsModel);
			});
			}

		 */

			responseService.setCode(0);
			responseService.setMessage("OK");
			responseService.setResult(true);
		}catch (Exception e ){
			e.printStackTrace();
			responseService.setCode(-1);
			responseService.setMessage(e.getMessage());
}


		return responseService;
	}

	@Override
	public GenericResponse<Page<ComboLayoutsCabeceraDto>> getOrderComboCatalogs(Integer idLayout, String grupo, PageParams pageParams) {
		GenericResponse<Page<ComboLayoutsCabeceraDto>> response = new GenericResponse<>();

		try{
			pageParams.setSort((pageParams.getSort()!=null)?pageParams.getSort():"ID_COMBO");
			pageParams.setSortDir("ASC");
			//crear utileria para simplificar codigo
			Pageable page = utileria.getPage(pageParams);

			if(idLayout==null){
				throw new Exception("idLayout es requerido");
			}

			LayoutsModel layout = jpaLayoutRepository.getById(idLayout);
			if (layout == null) {
				throw new Exception("idLayout no existe");
			}

			Page<ComboCabecera> comboMaestroPagina = comboRepository.findCombosAssignedToScopeByIdLayoutAndDesc(idLayout, pageParams.getCombo(), page);

			List<Integer> idOrderComboInPage = comboMaestroPagina.stream().map(x -> x.getIdOrderCombo()).collect(Collectors.toList());

			List<DevicesByComboInScope> devicesByComboInScopeList = ordersLayoutsCatalogsRepository.findAllDevicesFromComboAssignedToScope(idLayout, idOrderComboInPage);
			Map<Integer, List<DevicesByComboInScope>> devicesByComboInScopeMap = devicesByComboInScopeList
																					.stream()
																					.collect(Collectors.groupingBy(DevicesByComboInScope::getIdOrderCombo));

			List<ComboLayoutsCabeceraDto> resultComboEquipoDetalleInScopeList = new ArrayList<>();

			for (ComboCabecera comboMaestroInScope : comboMaestroPagina){
				ComboLayoutsCabeceraDto comboMaestroEquipoDetalle = new ComboLayoutsCabeceraDto();
				comboMaestroEquipoDetalle.setIdCombo(comboMaestroInScope.getIdCombo());
				comboMaestroEquipoDetalle.setNombreCombo(comboMaestroInScope.getNombreCombo());
				comboMaestroEquipoDetalle.setCantidad(comboMaestroInScope.getCantidad());

				List<DevicesByComboInScope> devicesInComboInScopeList = devicesByComboInScopeMap.get(comboMaestroInScope.getIdOrderCombo());

				comboMaestroEquipoDetalle.setTotalEquipos(devicesInComboInScopeList.size());
				comboMaestroEquipoDetalle.setResponsable(devicesInComboInScopeList
															.stream()
															.filter(y -> y.getResponsableIt() != null
																			&& !y.getResponsableIt().isEmpty()
																					&& y.getIdOrderCombo().equals(comboMaestroInScope.getIdOrderCombo()))
															.map(x -> x.getResponsableIt().trim())
															.distinct()
															.collect(Collectors.joining(",")));

				comboMaestroEquipoDetalle.setComboLayoutsDetalleDtos(devicesInComboInScopeList
																				.stream()
																				.map(x -> ComboLayoutsDetalleDto
																							.builder()
																								.idCatalogo(x.getIdCatalogo())
																								.idPrototipo(pageParams.getIdPrototipo())
																								.equipo(x.getEquipo())
																								.ubicacion(x.getUbicacion())
																								.imagenConfiguracion(x.getImagenConfiguracion())
																								.modeloNumeroParte(x.getModeloNumeroParte())
																								.tipo(x.getTipo())
																								.responsableIt(x.getResponsableIt())
																								.cantidadDispositivo(x.getCantidadDispositivo())
																							.build())
																				.collect(Collectors.toList()));

				resultComboEquipoDetalleInScopeList.add(comboMaestroEquipoDetalle);
			}

			response.setCode(0);
			response.setMessage("OK");
			response.setResult(new PageImpl<>(resultComboEquipoDetalleInScopeList, comboMaestroPagina.getPageable(), comboMaestroPagina.getTotalElements()));
		}catch (Exception e) {
			e.printStackTrace();
			response.setCode(-1);
			response.setMessage(e.getMessage());
		}

		return response;
	}

}
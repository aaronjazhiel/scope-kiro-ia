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
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsComboCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.SolicitudesRepository;
import com.walmart.mx.isd.scope.core.repositories.ViewScEquiposPrincipalRepository;
import com.walmart.mx.isd.scope.core.repositories.ViewScEquiposSecundarioRepository;
import com.walmart.mx.isd.scope.core.repositories.catalogoLayoutProjeccion;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.CatalogosService;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CatalogosServiceImpl implements CatalogosService{

	private  final CatalogosAdministracionRepository catalogosAdministracionRepository;
	private  final	CatalogosRepository catalogosRepository;
	private final	 OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;
	private  final 	EstatusService estatusService;
	private  final SolicitudesRepository solicitudesRepository;
	private final JpaLayoutRepository jpaLayoutRepository;
	private  final ViewScEquiposPrincipalRepository viewScEquiposPrincipalRepository;
	private  final ViewScEquiposSecundarioRepository viewScEquiposSecundarioRepository;
	private  final Utileria utileria;
	private final OrdersLayoutsComboCatalogsRepository ordersLayoutsComboCatalogsRepository;
	private  final ComboEquipoRepository comboEquipoRepository;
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
				throw  new Exception(" los id combo y layous son obligatorios");
			}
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
				/*	ordersLayoutsCatalogsModel = ordersLayoutsCatalogsRepository.findByIdLayoutsAndIdCatalogo(request.getIdLayout().longValue(),combo.getIdEquipo().longValue());

					if (ordersLayoutsCatalogsModel == null) {
						ordersLayoutsCatalogsModel = new OrdersLayoutsCatalogsModel();
					}else{
						jpaLayoutRepository.estatusPendienteAprobacion(request.getIdLayout());
					}

				 */
					ordersLayoutsCatalogsModel.setIdLayouts(Long.valueOf(request.getIdLayout()));
					ordersLayoutsCatalogsModel.setIdCatalogo(Long.valueOf(combo.getIdEquipo()));
					ordersLayoutsCatalogsModel.setEstatus(0);
					ordersLayoutsCatalogsModel.setIdEstatus(estatusService.findByIdEstatus(0).get());
					ordersLayoutsCatalogsModel.setCantidadDispositivos(String.valueOf(elt.getCantidad()));
					ordersLayoutsCatalogsModel.setIdOrderCombo(Math.toIntExact(orderComboBd.getIdOrderCombo()));
					ordersLayoutsCatalogsRepository.save(ordersLayoutsCatalogsModel);
				});
			}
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
	public GenericResponse<List<ComboLayoutsCabeceraDto>> getOrderComboCatalogs(Integer idLayout,String grupo) {
		GenericResponse<List<ComboLayoutsCabeceraDto>> responseService = new GenericResponse<>();
		try{
			List<Integer>status = new ArrayList<>();
			List<ComboLayoutsCabeceraDto> comboLayoutsCabeceraDtoList = new ArrayList<>();
			List<OrdersLayoutsComboCatalogsModel> orderCabecera;
			if(idLayout==null){
				throw new Exception(" idLayout  es obligatorio ");
			}
			LayoutsModel layout = jpaLayoutRepository.getById(idLayout);
			if (layout==null) {
				throw new Exception("no se encuent ra el idLayout ");
			}


			List<String> lista=catalogosRepository.findNombreAll();

			if (grupo==null||grupo.contains("PROTOTIPOS")||grupo.equals("MX-SCOPE-ADMIN")) {
				lista=lista;
			}else if (grupo.contains("PLATAFORMAS")) {
				lista.remove("UPS");
				lista.remove("TELECOMUNICACIONES");
				lista.remove("TELEFONIA");
			}else if (grupo.contains("GUIAS")) {
				lista.clear();
				lista.add("UPS");
			}else if (grupo.contains("TELECOMUNICACIONES")) {
				//solo //('TELECOMUNICACIONES', 'TELEFONIA
				lista.clear();
				lista.add("TELECOMUNICACIONES");
				lista.add("TELEFONIA");

			}
			status.add(1);
			Integer idPrototipo = layout.getIdPrototipo();

			orderCabecera = ordersLayoutsComboCatalogsRepository.findByIdLayouts(Long.valueOf(idLayout));
			if (orderCabecera ==null){
				throw new Exception("no se encuentra informacion relacionada al idLayout ");
			}

			log.info("response bd :{}",orderCabecera);

			for (OrdersLayoutsComboCatalogsModel cab : orderCabecera) {
				ComboCabecera cabeceraProjecion = comboRepository.findProjeccionCabeceraLayout(Math.toIntExact(cab.getIdCombo()), Math.toIntExact(cab.getIdLayouts()));

				if (cabeceraProjecion!=null){
				ComboLayoutsCabeceraDto comboLayoutsCabeceraDto = new ComboLayoutsCabeceraDto();
				comboLayoutsCabeceraDto.setIdCombo(cab.getIdCombo());
				comboLayoutsCabeceraDto.setIdLayouts(cab.getIdLayouts());
				comboLayoutsCabeceraDto.setNombreCombo(cabeceraProjecion.getNombreCombo());
				comboLayoutsCabeceraDto.setCantidad(cabeceraProjecion.getCantidad());
				comboLayoutsCabeceraDto.setResponsable(utileria.getDistinctValues(cabeceraProjecion.getResponsable()));


				List<ComboLayoutsDetalleDto> listComboDetalle = new ArrayList<>();
				List<catalogoLayoutProjeccion> detalle = ordersLayoutsCatalogsRepository.findByIdLayoutsAndIdOrderCombo(cab.getIdLayouts(), cab.getIdOrderCombo(), Long.valueOf(idPrototipo));


				log.info("detalle  flujo:{}", detalle);
				for (catalogoLayoutProjeccion dtl : detalle) {
					if (lista.contains(dtl.getTipo())) {

						ComboLayoutsDetalleDto comboLayoutsDetalleDto = new ComboLayoutsDetalleDto();
						comboLayoutsDetalleDto.setTipo(dtl.getTipo());
						comboLayoutsDetalleDto.setIdOrderCombo(dtl.getidOrderCOmbo());
						comboLayoutsDetalleDto.setIdOrden(dtl.getIdOrder());
						comboLayoutsDetalleDto.setIdCatalogo(Math.toIntExact(dtl.getIdCatalogo()));
						comboLayoutsDetalleDto.setEquipo(dtl.getEquipo());
						comboLayoutsDetalleDto.setUbicacion(dtl.getUbicacion());
						comboLayoutsDetalleDto.setCantidadDispositivos(dtl.getCantidad());
						comboLayoutsDetalleDto.setImagenConfiguracion(dtl.getImagenConfiguracion());
						comboLayoutsDetalleDto.setResponsable(dtl.getResponsable());
						comboLayoutsDetalleDto.setNumeroModelo(dtl.getNumeroModelo());
						comboLayoutsDetalleDto.setEstatus(dtl.getEstatus());
						comboLayoutsCabeceraDto.setCantidad(dtl.getCantidad());
						comboLayoutsDetalleDto.setIdPrototipo(dtl.getIdPrototipo());

						listComboDetalle.add(comboLayoutsDetalleDto);

					}
					comboLayoutsCabeceraDto.setComboLayoutsDetalleDtos(listComboDetalle);
				}

				comboLayoutsCabeceraDtoList.add(comboLayoutsCabeceraDto);
				}
			}


			responseService.setCode(0);
			responseService.setMessage("OK");
			responseService.setResult(comboLayoutsCabeceraDtoList);

		}catch (Exception e) {
			e.printStackTrace();
			responseService.setCode(-1);
			responseService.setMessage(e.getMessage());
		}
		return responseService;
	}
}





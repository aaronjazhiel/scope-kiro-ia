package com.walmart.mx.isd.scope.core.services.impl;

import com.microsoft.azure.storage.CloudStorageAccount;
import com.microsoft.azure.storage.OperationContext;
import com.microsoft.azure.storage.StorageException;
import com.microsoft.azure.storage.blob.BlobContainerPublicAccessType;
import com.microsoft.azure.storage.blob.BlobRequestOptions;
import com.microsoft.azure.storage.blob.CloudBlob;
import com.microsoft.azure.storage.blob.CloudBlobClient;
import com.microsoft.azure.storage.blob.CloudBlobContainer;
import com.microsoft.azure.storage.blob.CloudBlockBlob;
import com.microsoft.azure.storage.blob.ListBlobItem;
import com.walmart.mx.isd.scope.core.dto.AprobarFaseRequest;
import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.RequestLayout;
import com.walmart.mx.isd.scope.core.dto.TipoAprobacion;
import com.walmart.mx.isd.scope.core.dto.UserInfoRequest;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.FormatosNegocioProjection;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import com.walmart.mx.isd.scope.core.model.SolicitudProjection;
import com.walmart.mx.isd.scope.core.repositories.EstatusRepository;
import com.walmart.mx.isd.scope.core.repositories.FormatosNegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.HistorialComentarioRepository;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.repositories.LayoutCustomRepository;
import com.walmart.mx.isd.scope.core.repositories.OrdersLayoutsCatalogsRepository;
import com.walmart.mx.isd.scope.core.repositories.SolicitudesRepository;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.response.LayoutsResponse;
import com.walmart.mx.isd.scope.core.services.EstatusService;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.utils.ExternalService;
import com.walmart.mx.isd.scope.core.utils.ScopeUtils;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class LayoutInterfaceServiceImpl implements LayoutInterfaceService {

	@Value("${walmart.blobstorage.connectionString}")
	String connectionString;

	@Value("${walmart.blobstorage.defaultContainer}")
	String defaultContainer;

	@Autowired
	EstatusRepository estatusRepository;

	@Autowired
	JpaLayoutRepository jpaLayoutRepository;

	@Autowired
	Utileria utileria;

	@Autowired
	LayoutCustomRepository layoutCustomRepository;

	@Autowired
	EstatusService estatusService;

	private final SolicitudesRepository solicitudesRepository;
	private final FormatosNegocioRepository formatosNegocioRepository;
	private final HistorialComentarioRepository historialComentarioRepository;
	private final OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository;
	private final ExternalService externalService;
	private final OAuth2AuthorizedClientService authorizedClientService;

	public LayoutInterfaceServiceImpl(SolicitudesRepository solicitudesRepository, FormatosNegocioRepository formatosNegocioRepository, HistorialComentarioRepository historialComentarioRepository, OrdersLayoutsCatalogsRepository ordersLayoutsCatalogsRepository, ExternalService externalService, OAuth2AuthorizedClientService authorizedClientService){
		this.solicitudesRepository = solicitudesRepository;
		this.formatosNegocioRepository = formatosNegocioRepository;
		this.historialComentarioRepository = historialComentarioRepository;
		this.ordersLayoutsCatalogsRepository = ordersLayoutsCatalogsRepository;
		this.externalService = externalService;
		this.authorizedClientService = authorizedClientService;
	}

	@Override
	@Transactional
	public void guardarLayouts(LayoutsModel layouts) {
		jpaLayoutRepository.save(layouts);

	}

	@Override
	public GenericResponse<Page<SolicitudProjection>> getSolicitudes(String grupo, Integer idFormato, Integer idEstatus, String descSolicitud, PageParams pageParams, String uuid) {
		GenericResponse<Page<SolicitudProjection>> response = new GenericResponse<>();

		try{
			Integer pageNumber = (pageParams.getPageNumber() != null) ? pageParams.getPageNumber() : 0;
			Integer pageSize = (pageParams.getPageSize() != null) ? pageParams.getPageSize() : 10;

			List<Sort.Order> orders = new ArrayList<>();
			orders.add(new Sort.Order(Sort.Direction.DESC, "FECHA_CARGA"));

			Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(orders));

			List<Integer> idEstatusListPendientesAprobadasRechazadas = Arrays.asList(0,1,2);
			List<Integer> idEstatusListAprobadas = Arrays.asList(1);

			Page<SolicitudProjection> result;

			if(Arrays.asList("MX-SCOPE-APROBADOR-PROTOTIPOS","MX-SCOPE-ADMIN").contains(grupo)){
				//result = solicitudesRepository.findByIdEstatusIdEstatusIn(idEstatusListPendientesAprobadasRechazadas, pageable);
				result = solicitudesRepository.findAllByParams(idEstatusListPendientesAprobadasRechazadas, null, idFormato, null, idEstatus, descSolicitud, pageable);
			}else if(Arrays.asList("MX-SCOPE-APROBADOR-PLATAFORMAS-COMPONENTES","MX-SCOPE-APROBADOR-TELECOMUNICACIONES-TELEFONIA","MX-SCOPE-APROBADOR-GUIAS-MECANICAS").contains(grupo)){
				//result = solicitudesRepository.findByIdEstatusIdEstatusInAndTipoSolicitud(idEstatusListPendientesAprobadasRechazadas, "SCOPE", pageable);
				result = solicitudesRepository.findAllByParams(idEstatusListPendientesAprobadasRechazadas, null, idFormato, "SCOPE", idEstatus, descSolicitud, pageable);
			}else if(Arrays.asList("MX-SCOPE-W2","MX-SCOPE-B3","MX-SCOPE-SAMS").contains(grupo)) {
				//Validar que los grupos de operadores especifiquen formato negocio seleccionado
				if(idFormato == null){
					throw new BusinessException("El parámetro idFormato es requerido");
				}

				String descNegocio = null;
				if(grupo.equalsIgnoreCase("MX-SCOPE-W2")){
					descNegocio = "W2";
				}else if(grupo.equalsIgnoreCase("MX-SCOPE-B3")){
					descNegocio = "B3";
				}else if(grupo.equalsIgnoreCase("MX-SCOPE-SAMS")){
					descNegocio = "SAMS";
				}else{
					throw new BusinessException("Grupo inválido para consultar solicitudes con idFormato");
				}

				List<FormatosNegocioProjection> formatosNegocioValidos = formatosNegocioRepository.findByIdFormatoAndDescNegocio(idFormato, descNegocio);
				if(formatosNegocioValidos == null || formatosNegocioValidos.isEmpty()){
					throw new BusinessException("No existe relación entre idFormato y grupo");
				}else if(formatosNegocioValidos.size() > 1){
					throw new BusinessException("Existe mas de una relación entre idFormato y grupo");
				}

				Integer idNegocio = formatosNegocioValidos.get(0).getIdNegocio();

				result = solicitudesRepository.findAllByParams(idEstatusListPendientesAprobadasRechazadas, idNegocio, idFormato, null, idEstatus, descSolicitud, pageable);
				//result = solicitudesRepository.findByIdEstatusInAndIdNegocioAndIdFormatoNegocio(idEstatusListPendientesAprobadasRechazadas, idNegocio, idFormato, pageable);
			}else if(Arrays.asList("MX-SCOPE-COMPRAS").contains(grupo)) {
				result = solicitudesRepository.findAllByParams(idEstatusListAprobadas, null, idFormato, null, null, descSolicitud, pageable);
				//result = solicitudesRepository.findByIdEstatusIdEstatusIn(idEstatusListAprobadas, pageable);
			}else{
				throw new BusinessException("Grupo inválido para consultar solicitudes");
			}

			response.setCode(0);
			response.setMessage("OK");
			response.setResult(result);
		}catch (BusinessException ex){
			log.warn("getSolicitudes::BUSINESS_EXCEPTION: {}", ex.getMessage());
			response.setCode(ex.getCode());
			response.setMessage(ex.getMessage());
		}catch (Exception ex){
			log.error("getSolicitudes::GENERAL_EXCEPTION: " + uuid, ex);
			response.setCode(-1);
			response.setMessage("Excepcion No Esperada: " + uuid);
		}

		return response;
	}

	@Override
	@Transactional
	public GenericResponse<Boolean> aprobarFaseSolicitud(AprobarFaseRequest request, String uuid) {
		GenericResponse<Boolean> response = new GenericResponse<>();

		try{
			Integer idLayout = request.getIdLayouts();
			String grupo = request.getGrupo();
			TipoAprobacion tipoAprobacion = request.getTipo();
			Integer idEstatus = request.getIdEstatus();
			String comentarios = request.getComentarios();

			EstatusModel estatusModel;
			if(!Arrays.asList(1,2).contains(idEstatus)){ //1=APROBADO 2=RECHAZADO
				throw new BusinessException("El parámetro idEstatus no es válido");
			}else{
				Optional<EstatusModel> optEstatus = estatusRepository.findById(idEstatus);
				estatusModel = optEstatus.get();
			}

			Optional<LayoutsModel> optSolicitud = solicitudesRepository.findById(idLayout);
			if(!optSolicitud.isPresent()){
				throw new BusinessException("La solicitud no existe");
			}
			LayoutsModel solicitud = optSolicitud.get();

			if (tipoAprobacion.equals(TipoAprobacion.PROTOTIPOS)){
				if(!Arrays.asList("MX-SCOPE-APROBADOR-PROTOTIPOS",
						"MX-SCOPE-ADMIN").contains(grupo)){
					throw new BusinessException("El grupo no tiene permisos para ejecutar esta aprobación/rechazo");
				}

				// Validar porque hay dos momentos en la que apruba prototipos, al inicio y al final cuando ya los demas han aprobado
				if(solicitud.getTipoSolicitud().equals("LAYOUT")){
					// PRIMER MOMENTO
					solicitud.setIdEstatus(estatusModel);
					if(estatusModel.getDescEstatus().equalsIgnoreCase("Aprobado")){
						solicitud.setTipoSolicitud("SCOPE");
					}
					this.guardarComentarios(solicitud, comentarios, estatusModel.getDescEstatus(),solicitud.getTipoSolicitud(),request.getTipo().name());
				}else if(solicitud.getTipoSolicitud().equals("SCOPE")){
					// SEGUNDO MOMENTO
					List<Integer> estadoAprobacionList = ScopeUtils.convertStringToList(solicitud.getEstadoAprobacion());
					List<Integer> estadoRechazoList = ScopeUtils.convertStringToList(solicitud.getRechazo());
					if(estatusModel.getDescEstatus().equalsIgnoreCase("Aprobado")){
						if(!estadoAprobacionList.containsAll(Arrays.asList(3,4,5))){
							throw new BusinessException("El SCOPE aún no cuenta con el VoBo de los aprobadores");
						}

						if(estadoRechazoList.contains(tipoAprobacion.getIdAprobacion())){
							estadoRechazoList.remove(tipoAprobacion.getIdAprobacion());
						}

						estadoAprobacionList.add(tipoAprobacion.getIdAprobacion());

						// Actualizar estatus ACTIVO de equipos asociados a este SCOPE
						ordersLayoutsCatalogsRepository.updateEstatusByIdLayout(solicitud.getIdLayouts(), 1);
					}else if(estatusModel.getDescEstatus().equalsIgnoreCase("Rechazado")){
						if(estadoAprobacionList.contains(tipoAprobacion.getIdAprobacion())){
							estadoAprobacionList.remove(tipoAprobacion.getIdAprobacion());
						}

						estadoRechazoList.add(tipoAprobacion.getIdAprobacion());
					}

					solicitud.setEstadoAprobacion(ScopeUtils.convertListToString(estadoAprobacionList));
					solicitud.setRechazo(ScopeUtils.convertListToString(estadoRechazoList));

					this.guardarComentarios(solicitud, comentarios, estatusModel.getDescEstatus(),solicitud.getTipoSolicitud(),request.getTipo().name());
				}else{
					throw new BusinessException("El tipoSolicitud es inválido: " + solicitud.getTipoSolicitud());
				}
			}else if (tipoAprobacion.equals(TipoAprobacion.COMPONENTES) || tipoAprobacion.equals(TipoAprobacion.GUIAS_MECANICAS) || tipoAprobacion.equals(TipoAprobacion.TELCO_TELEFONIA)){
				if((tipoAprobacion.equals(TipoAprobacion.COMPONENTES) && !Arrays.asList("MX-SCOPE-APROBADOR-PLATAFORMAS-COMPONENTES", "MX-SCOPE-ADMIN").contains(grupo))
						|| (tipoAprobacion.equals(TipoAprobacion.TELCO_TELEFONIA) && !Arrays.asList("MX-SCOPE-APROBADOR-TELECOMUNICACIONES-TELEFONIA", "MX-SCOPE-ADMIN").contains(grupo))
						|| (tipoAprobacion.equals(TipoAprobacion.GUIAS_MECANICAS) && !Arrays.asList("MX-SCOPE-APROBADOR-GUIAS-MECANICAS", "MX-SCOPE-ADMIN").contains(grupo))){
					throw new BusinessException("El grupo no tiene permisos para ejecutar esta aprobación/rechazo");
				}

				List<Integer> estadoAprobacionList = ScopeUtils.convertStringToList(solicitud.getEstadoAprobacion());
				List<Integer> estadoRechazoList = ScopeUtils.convertStringToList(solicitud.getRechazo());
				if(estatusModel.getDescEstatus().equalsIgnoreCase("Aprobado")){
					if((estadoAprobacionList.contains(TipoAprobacion.COMPONENTES.getIdAprobacion()) && tipoAprobacion.equals(TipoAprobacion.COMPONENTES))
							|| (estadoAprobacionList.contains(TipoAprobacion.TELCO_TELEFONIA.getIdAprobacion()) && tipoAprobacion.equals(TipoAprobacion.TELCO_TELEFONIA))
							|| (estadoAprobacionList.contains(TipoAprobacion.GUIAS_MECANICAS.getIdAprobacion()) && tipoAprobacion.equals(TipoAprobacion.GUIAS_MECANICAS))){
						throw new BusinessException("El SCOPE ya cuenta con aprobación de " + tipoAprobacion);
					}

					if(estadoRechazoList.contains(tipoAprobacion.getIdAprobacion())){
						estadoRechazoList.removeIf(person -> person.longValue()==tipoAprobacion.getIdAprobacion());
					}

					estadoAprobacionList.add(tipoAprobacion.getIdAprobacion());
				}else if(estatusModel.getDescEstatus().equalsIgnoreCase("Rechazado")){
					if((estadoRechazoList.contains(TipoAprobacion.COMPONENTES.getIdAprobacion()) && tipoAprobacion.equals(TipoAprobacion.COMPONENTES))
							|| (estadoRechazoList.contains(TipoAprobacion.TELCO_TELEFONIA.getIdAprobacion()) && tipoAprobacion.equals(TipoAprobacion.TELCO_TELEFONIA))
							|| (estadoRechazoList.contains(TipoAprobacion.GUIAS_MECANICAS.getIdAprobacion()) && tipoAprobacion.equals(TipoAprobacion.GUIAS_MECANICAS))){
						throw new BusinessException("El SCOPE ya cuenta con rechazo de " + tipoAprobacion);
					}

					if(estadoAprobacionList.contains(tipoAprobacion.getIdAprobacion())){
						estadoAprobacionList.remove(tipoAprobacion.getIdAprobacion());
					}

					estadoRechazoList.add(tipoAprobacion.getIdAprobacion());
				}

				solicitud.setEstadoAprobacion(ScopeUtils.convertListToString(estadoAprobacionList));
				solicitud.setRechazo(ScopeUtils.convertListToString(estadoRechazoList));

				this.guardarComentarios(solicitud, comentarios, estatusModel.getDescEstatus(),solicitud.getTipoSolicitud(),request.getTipo().name());

				// Valida si el campo estadoAprobacion ya tiene los mismos elementos que flujoAprobacion
//				List<Integer> flujoAprobacionList = ScopeUtils.convertStringToList(solicitud.getFlujoAprobacion());
//				if(estadoAprobacionList.containsAll(flujoAprobacionList)){
//					// Cambia SCOPE a estatus APROBADO
//					Optional<EstatusModel> optEstatusAprobado = estatusRepository.findById(1);
//					solicitud.setIdEstatus(optEstatusAprobado.get());
//				}
			}else{
				throw new BusinessException("El tipoAprobacion no es válido: " + tipoAprobacion);
			}

			solicitud.setUltimaModificacion(ScopeUtils.obtenerFechaActualMx());
			solicitudesRepository.save(solicitud);

			response.setCode(0);
			response.setMessage("OK");
			response.setResult(true);
		}catch (BusinessException ex){
			log.warn("aprobarFaseSolicitud::BUSINESS_EXCEPTION: {}", ex.getMessage());
			response.setCode(ex.getCode());
			response.setMessage(ex.getMessage());
		}catch (Exception ex){
			ex.printStackTrace();
			log.error("aprobarFaseSolicitud::GENERAL_EXCEPTION: " + uuid, ex);
			response.setCode(-1);
			response.setMessage("Excepcion No Esperada: " + uuid);
		}

		return response;
	}

	private void guardarComentarios(LayoutsModel solicitud, String comentarios,String descEstatusFase,String tipoSolicitud,String perfilValidacion){
		ScHistorialComentario scHistorialComentario = new ScHistorialComentario();
		scHistorialComentario.setIdLayout(solicitud);
		scHistorialComentario.setComentario(descEstatusFase + " - " + comentarios);
		scHistorialComentario.setFechaComentario(ScopeUtils.obtenerFechaActualMx());
		scHistorialComentario.setUsuario(this.getUserId());
		scHistorialComentario.setTipoSolicitud(tipoSolicitud);
		scHistorialComentario.setPerfilValidacion(perfilValidacion);
		historialComentarioRepository.save(scHistorialComentario);
	}

	private String getUserId(){
		UserInfoRequest userIfo = externalService.getUserInfo();
		return  userIfo.getNombreUsuario();
	}

	@Override
	public Page<LayoutsModel>  obtenerLayouts(LayoutsRequest repositoryRequest, PageParams pageParams,String idOperation) {
		List<LayoutsResponse> result = null;
		Page<LayoutsModel> resp=null;
		try{
			Integer pageNumber = (pageParams.getPageNumber()!=null)?pageParams.getPageNumber():0;
			Integer pageSize = (pageParams.getPageSize()!=null)?pageParams.getPageSize():10;

			pageParams.setPageNumber(pageNumber);
			pageParams.setPageSize(pageSize);
			Pageable page = PageRequest.of(pageNumber, pageSize);

			Integer resultInt = layoutCustomRepository.countAllByExample(repositoryRequest);
			List<LayoutsModel> x = layoutCustomRepository.findAllByExample(repositoryRequest, pageParams);
			utileria.getEstadoLayous();

			result = new LinkedList<>();
			if(x != null && !x.isEmpty()){
				result = x.stream().map(y -> LayoutsResponse
								.builder()
								.idLayouts(y.getIdLayouts())
								.idPrototipo(y.getIdPrototipo())
								.layoutCad(y.getLayoutCad())
								.layoutPdf(y.getLayoutPdf())
								.fechaCarga(y.getFechaCarga())
								.idEstatus(y.getIdEstatus().getIdEstatus())
								.ultimaModificacion(y.getUltimaModificacion())
								.comentarios(y.getComentarios())
								.flujoAprobacion(y.getFlujoAprobacion())
								.rechazo(y.getRechazo())
								.estadoAprobacion(y.getEstadoAprobacion())
								.descEstatus(utileria.recoveryCatalogs(y.getIdEstatus().getIdEstatus().toString()))
								.tipoSolicitud(y.getTipoSolicitud())
								.build())
						.collect(Collectors.toList());
			}
			resp = new PageImpl(result, page, resultInt);
		}catch (Exception e ){
			e.printStackTrace();
		}
		return resp;
	}

	@Override
	public LayoutsModel getLayout(Integer idLayout) {
		return jpaLayoutRepository.findByIdLayout(idLayout);
	}

	@Override
	public LayoutsModel updateLayout(LayoutsModel layoutsModel) {
		return jpaLayoutRepository.save(layoutsModel);
	}

	@Override
	public void blobPrototipos(MultipartFile prototipos) {
		String storageConnectionAzure = connectionString;
		String nameContainer = defaultContainer;
		try {
			CloudStorageAccount storageAccount = CloudStorageAccount.parse(storageConnectionAzure);
			CloudBlobClient blobClient = storageAccount.createCloudBlobClient();
			CloudBlobContainer container = blobClient.getContainerReference(nameContainer);
			container.createIfNotExists(BlobContainerPublicAccessType.OFF, new BlobRequestOptions(),
					new OperationContext());

			CloudBlockBlob blobprototipos = container.getBlockBlobReference(prototipos.getOriginalFilename());
			blobprototipos.upload(prototipos.getInputStream(), prototipos.getSize());

		} catch (Exception e) {
			log.error("Error al cargar el archivo: " + prototipos.getOriginalFilename() + " :" + e);
		}
	}



	public String findEstatusSolicitud(long idLayout) {
		return jpaLayoutRepository.findEstatusSolicitud(idLayout);
	}

	@Override
	public ByteArrayInputStream descargarFicha(String nombre) throws IOException{
		ByteArrayInputStream byteArrayInputStream = null;
		InputStream inputStream = null;
		try {

			CloudStorageAccount storageAccount = CloudStorageAccount.parse(connectionString);
			CloudBlobClient blobClient = storageAccount.createCloudBlobClient();
			CloudBlobContainer container = blobClient.getContainerReference(defaultContainer);

			for (ListBlobItem blobItem : container.listBlobs()) {
				if (blobItem instanceof CloudBlob) {
					CloudBlob blob = (CloudBlob) blobItem;
					if (nombre.equals(blob.getName())) {

						log.info("blob: " + blob.getName());
						inputStream = blob.openInputStream();
						byte[] buff = new byte[8000];
						int bytesRead = 0;

						ByteArrayOutputStream bao = new ByteArrayOutputStream();
						while ((bytesRead = inputStream.read(buff)) != -1) {
							bao.write(buff, 0, bytesRead);
						}

						byte[] data = bao.toByteArray();
						byteArrayInputStream = new ByteArrayInputStream(data);
						return byteArrayInputStream;

					}

				}
			}

		} catch (StorageException e) {
			log.error("Error StorageException: " + e);
			e.printStackTrace();
		} catch (URISyntaxException e) {
			log.error("Error URISyntaxException: " + e);
		} catch (InvalidKeyException e) {
			log.error("Error InvalidKeyException: " + e);
		} catch (IOException e) {
			log.error("Error IOExep: " + e);
		} finally {
			log.info("Se ejecuta la sentencia finally");
			inputStream.close();
		}

		return byteArrayInputStream;
	}

	@Override
	public Page<LayoutsModel> getSolicitudesAprobadores(PageParams pageParams, String idOperation) {
		return null;
	}

	@Override
	public List<LayoutsModel> LayoutsEstatusAprobaciones() {
		return jpaLayoutRepository.LayoutsEstatusAprobaciones();
	}

	@Override
	public List<LayoutsModel> getSolicitudesCompras() {
		return null;
	}

	@Override
	public List<LayoutsModel> getSolicitudesAprobadoresCatalogos() {
		return null;
	}

	@Override
	public GenericResponse<Boolean> guardarArchvos(RequestLayout request,String uuid) {
		GenericResponse<Boolean> responseService =new GenericResponse<>();
		try {
			//validacion de nombre de archivo
			request.getDescripcion().forEach(elt ->
					utileria.isValidFile(elt.getOriginalFilename())
			);

			UserInfoRequest userInfo = externalService.getUserInfo();
			LayoutsModel laymodel = null;

			if (request.getIdLayouts() == null) {
				laymodel = new LayoutsModel();
				laymodel.setTipoSolicitud("LAYOUT");
				laymodel.setFlujoAprobacion("3,4,5,6");
				laymodel.setIdPrototipo(Integer.valueOf(request.getPrototipo()));
			} else {
				laymodel = jpaLayoutRepository.findByIdLayout(request.getIdLayouts());
				laymodel.setTipoSolicitud(laymodel.getTipoSolicitud());
			}

			for (MultipartFile prototipo : request.getDescripcion()) {
				if (prototipo.getOriginalFilename().contains(".pdf")) {
					laymodel.setLayoutPdf(prototipo.getOriginalFilename());
					this.blobPrototipos(prototipo);
				} else {
					laymodel.setLayoutCad(prototipo.getOriginalFilename());
					this.blobPrototipos(prototipo);
				}
				laymodel.setIdEstatus(estatusService.findByIdEstatus(0).get());
				Date fechaHoraActual = ScopeUtils.obtenerFechaActualMx();
				laymodel.setFechaCarga(fechaHoraActual);
				laymodel.setUltimaModificacion(fechaHoraActual);
				laymodel.setUsrPropietario(userInfo.getNombreUsuario());
				jpaLayoutRepository.save(laymodel);
				log.info("Se guardo correctamente el layout.");
			}
			responseService.setCode(0);
			responseService.setMessage("OK");
			responseService.setResult(true);
		} catch (Exception e){
			responseService.setCode(-1);
			responseService.setMessage(uuid+e.getMessage());
			log.error("guardarArchvos::id:{},{}",uuid,e.getMessage());
		}
		return responseService;
	}
}

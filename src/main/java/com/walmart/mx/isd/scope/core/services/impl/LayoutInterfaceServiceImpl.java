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
import com.walmart.mx.isd.scope.core.dto.LayoutsRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.repositories.EstatusRepository;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.repositories.LayoutCustomRepository;
import com.walmart.mx.isd.scope.core.response.LayoutsResponse;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;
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

	@Override
	@Transactional
	public void guardarLayouts(LayoutsModel layouts) {
		jpaLayoutRepository.save(layouts);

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


}

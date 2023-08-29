package com.walmart.mx.isd.scope.core.services.impl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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
import com.walmart.mx.isd.scope.core.model.LayoutsModel;
import com.walmart.mx.isd.scope.core.repositories.JpaLayoutRepository;
import com.walmart.mx.isd.scope.core.services.LayoutInterfaceService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LayoutInterfaceServiceImpl implements LayoutInterfaceService {

	@Value("${walmart.blobstorage.connectionString}")
	String connectionString;

	@Value("${walmart.blobstorage.defaultContainer}")
	String defaultContainer;

	@Autowired
	JpaLayoutRepository jpaLayoutRepository;

	@Override
	@Transactional
	public void guardarLayouts(LayoutsModel layouts) {
		jpaLayoutRepository.save(layouts);

	}

	@Override
	public List<LayoutsModel> obtenerLayouts(long idFormato) {
		return jpaLayoutRepository.fetchLayoutEstatusDataInnerJoin(idFormato);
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
	public List<LayoutsModel> getSolicitudesAprobadores() {
		return jpaLayoutRepository.getSolicitudesAprobadores();
	}
	
	@Override
	public List<LayoutsModel> LayoutsEstatusAprobaciones() {
		return jpaLayoutRepository.LayoutsEstatusAprobaciones();
	}

	@Override
	public List<LayoutsModel> getSolicitudesCompras() {
		return jpaLayoutRepository.getSolicitudesCompras();
	}

	@Override
	public List<LayoutsModel> getSolicitudesAprobadoresCatalogos() {
		return jpaLayoutRepository.getSolicitudesAprobadoresCatalogos();
	}

}

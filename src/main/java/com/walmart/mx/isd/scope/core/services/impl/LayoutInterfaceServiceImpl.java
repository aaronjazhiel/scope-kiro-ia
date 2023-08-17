package com.walmart.mx.isd.scope.core.services.impl;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.microsoft.azure.storage.CloudStorageAccount;
import com.microsoft.azure.storage.OperationContext;
import com.microsoft.azure.storage.blob.BlobContainerPublicAccessType;
import com.microsoft.azure.storage.blob.BlobRequestOptions;
import com.microsoft.azure.storage.blob.CloudBlobClient;
import com.microsoft.azure.storage.blob.CloudBlobContainer;
import com.microsoft.azure.storage.blob.CloudBlockBlob;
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

	@Override
	public List<LayoutsModel> LayoutsEstatusAprobaciones() {
		return jpaLayoutRepository.LayoutsEstatusAprobaciones();
	}
}

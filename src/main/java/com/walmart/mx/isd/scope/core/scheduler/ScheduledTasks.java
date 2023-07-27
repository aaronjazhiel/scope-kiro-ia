package com.walmart.mx.isd.scope.core.scheduler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.walmart.mx.isd.scope.core.model.ScCatalogosModel;
import com.walmart.mx.isd.scope.core.services.CatalogosService;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ScheduledTasks {
	
	@Autowired
	CatalogosService catalogosService;
	
//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivos() throws IOException, ParseException {
		List<ScCatalogosModel> catalogos = new ArrayList<>();
		File file = new File("C:\\Users\\vn53j8d\\Documents\\SCOPE\\Scope Sistemas BAE Emisión 2023.csv");
		InputStream is = new FileInputStream(file);
		BufferedReader fileReader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
		String line;
		StringBuilder sb = new StringBuilder();

		while ((line = fileReader.readLine()) != null) {
			sb.append(line + System.lineSeparator());
		}
		fileReader.close();
		String text = sb.toString();

		for (String linea : text.split("\r\n")) {
			if (!linea.contains("EQUIPO,")) {
				String[] array = linea.split(",");
				List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
				ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {
//					log.info("datos: " + array.length);
//					log.info("array: " + i + " :" + array[i]);
					if (i == 0) {
						scCatalogosModel.setEquipo(array[i].trim());
					}
					if (i == 1) {
						scCatalogosModel.setTipo(array[i].trim());
					}
					if (i == 2) {
						scCatalogosModel.setUbicacion(array[i].trim());
					}
					if (i == 3) {
						scCatalogosModel.setOpcion(array[i].trim());
					}
					if (i == 4) {
						scCatalogosModel.setImagenConfiguracion(array[i].trim());
					}
					if (i == 5) {
						scCatalogosModel.setModeloNumeroParte(array[i].trim());
					}
					if (i == 6) {
						scCatalogosModel.setResponsableIt(array[i].trim());
					}
					if (i == 7) {
						scCatalogosModel.setProveedor(array[i].trim());
					}
					if (i == 8) {
						scCatalogosModel.setDescripcion(array[i].trim());
					}

					if (i == 9) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdPrototipo(3);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						catalogosTemp.add(scCatalogosModelTemp);
					}

					if (i == 10) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdPrototipo(4);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						catalogosTemp.add(scCatalogosModelTemp);

					}

					if (i == 11) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdPrototipo(5);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						catalogosTemp.add(scCatalogosModelTemp);
						if (array.length < 13) {
							catalogosTemp.forEach(v ->{
								v.setUltimaModificacion(null);
							});
							catalogos.addAll(catalogosTemp);

						}
					}
						
					
					if (i == 12) {
						if (array[i] != null || !array[i].isEmpty()) {				
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[i]);
							catalogosTemp.forEach(v ->{
								v.setUltimaModificacion(date);
							});
						}
						catalogos.addAll(catalogosTemp);
					}

				}
			}

		}

		log.info("Catalogo datos a guardar: " + catalogos.size());
		catalogosService.guardarCatalogo(catalogos);
		log.info("Termina");
	}

}

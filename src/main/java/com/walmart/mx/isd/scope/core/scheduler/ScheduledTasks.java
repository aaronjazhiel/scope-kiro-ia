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



	public void cargarCatalogos(Integer tipo) throws IOException, ParseException {

		switch (tipo){
			case 1 :
				cargaArchivossupercenter();
				break;
			case 2:
				cargaArchivoswalmart();
				break;
			case  3 :
				cargaArchivosbae();
				break;
			case 4 :
				cargaArchivosbogedaemision();
				break;
			case 5:
				cargaArchivosbodega();
				break;
			case 6 :
				cargaArchivossams();
				break;
		}

		log.info("Termina TODO");



	}


//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivosbae() throws IOException, ParseException {
		ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
		List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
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
				catalogosTemp = new ArrayList<>();
				scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {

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
						if (array.length < 13) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[12]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);
					}

					if (i == 10) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(4);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 13) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[12]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);

					}

					if (i == 11) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(5);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						catalogosTemp.add(scCatalogosModelTemp);
						if (array.length < 13) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[12]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);

					}

				}
			}

		}

//		log.info("Catalogo datos a guardar: " + catalogos.size());
//		catalogosService.guardarCatalogo(catalogos);
		log.info("Termina");
	}

//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivosbodega() throws IOException, ParseException {
		ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
		List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
		File file = new File("C:\\Users\\vn53j8d\\Documents\\SCOPE\\SCOPE Sistemas Bodega Aurrera Emisión 2023.csv");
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
			if (!linea.contains("PLATAFORMA,")) {
				String[] array = linea.split(",");
				catalogosTemp = new ArrayList<>();
				scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {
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
						scCatalogosModelTemp.setIdPrototipo(9);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 12) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[11]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);
					}

					if (i == 10) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(10);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 12) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[11]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);

					}
				}

			}

			log.info("Termina");
		}

	}
	
//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivosbogedaemision() throws IOException, ParseException {
		ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
		List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
		File file = new File("C:\\Users\\vn53j8d\\Documents\\SCOPE\\SCOPE Sistemas Mi Bodega Emisión 2023.csv");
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
				catalogosTemp = new ArrayList<>();
				scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {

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
						scCatalogosModelTemp.setIdPrototipo(6);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 13) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						}else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[12]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);
					}

					if (i == 10) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(7);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 13) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						}else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[12]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);


					}

					if (i == 11) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(8);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						catalogosTemp.add(scCatalogosModelTemp);
						if (array.length < 13) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						}else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[12]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);

					}
						
				
				}
			}

		}

//		log.info("Catalogo datos a guardar: " + catalogos.size());
//		catalogosService.guardarCatalogo(catalogos);
		log.info("Termina");
	}
	
	
//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivossams() throws IOException, ParseException {
		ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
		List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
		File file = new File("C:\\Users\\vn53j8d\\Documents\\SCOPE\\SCOPE Sistemas Sam´s Emision 2023.csv");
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
				catalogosTemp = new ArrayList<>();
				scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {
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
						scCatalogosModelTemp.setIdPrototipo(11);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 12) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[11]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);
					}

					if (i == 10) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(12);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 12) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[11]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);

					}
				}

			}

			log.info("Termina");
		}

	}
	
//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivossupercenter() throws IOException, ParseException {
		ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
		List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
		File file = new File("C:\\Users\\vn53j8d\\Documents\\SCOPE\\SCOPE Sistemas Supercenter Emisión 2023.csv");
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
				catalogosTemp = new ArrayList<>();
				scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {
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
						scCatalogosModelTemp.setIdPrototipo(0);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 12) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[11]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);
					}

					if (i == 10) {
						ScCatalogosModel scCatalogosModelTemp = new ScCatalogosModel();
						scCatalogosModelTemp = scCatalogosModel;
						scCatalogosModelTemp.setIdCatalogo(null);
						scCatalogosModelTemp.setIdPrototipo(1);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 12) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[11]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);

					}
				}

			}

			log.info("Termina");
		}

	}
	
	
//	@Scheduled(cron = "0 0/5 * * * *", zone = "America/Mexico_City")
	public void cargaArchivoswalmart() throws IOException, ParseException {
		ScCatalogosModel scCatalogosModel = new ScCatalogosModel();
		List<ScCatalogosModel> catalogosTemp = new ArrayList<>();
		File file = new File("C:\\Users\\vn53j8d\\Documents\\SCOPE\\Scope Sistemas Walmart Express Emisión 2023.csv");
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
				catalogosTemp = new ArrayList<>();
				scCatalogosModel = new ScCatalogosModel();
				for (int i = 0; i < array.length; i++) {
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
						scCatalogosModelTemp.setIdPrototipo(2);
						scCatalogosModelTemp.setCantidadDispositivo(Long.valueOf(array[i].trim()));
						if (array.length < 11) {
							scCatalogosModelTemp.setUltimaModificacion(null);
						} else {
							Date date = new SimpleDateFormat("dd/MM/yyyy").parse(array[10]);
							scCatalogosModelTemp.setUltimaModificacion(date);
						}
						catalogosService.guardarCatalogo(scCatalogosModelTemp);
					}

				}

			}

			log.info("Termina");
		}

	}
	
}

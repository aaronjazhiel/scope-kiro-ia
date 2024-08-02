package com.walmart.mx.isd.scope.core.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import com.walmart.mx.isd.scope.core.dto.OrderDTO;
import com.walmart.mx.isd.scope.core.model.LayoutsModel;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ScopeUtils {

	public static Date obtenerFechaActualMx() {
		Instant now = Instant.now();
		ZonedDateTime zoneIdMx = now.atZone(ZoneId.of("America/Mexico_City"));
		log.info("Se obtiene fecha con horario America/Mexico_City: " + zoneIdMx);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constantes.FORMATO_FECHA);

		String nuevaFecha = zoneIdMx.format(formatter);
		Date dateExternal = new Date();
		try {
			DateFormat dateFormat = new SimpleDateFormat(Constantes.FORMATO_FECHA, new Locale("mx", "MX"));
			Date fechaConvertida;
			fechaConvertida = dateFormat.parse(nuevaFecha);
			dateExternal = fechaConvertida;
		} catch (ParseException e1) {
			dateExternal = new Date();
			log.error("ErrorExcepcion: No se pudo convertir la fecha - error: " + e1);
		}

		return dateExternal;
	}

	public static List<Integer> convertStringToList(String numbers) {
		if(numbers == null || numbers.isEmpty()){
			return new ArrayList<>();
		}

		String[] numberArray = numbers.split(",");

		return Arrays.stream(numberArray)
					 .map(Integer::parseInt)
					 .distinct()
					 .sorted()
					 .collect(Collectors.toList());
	}

	public static String convertListToString(List<Integer> numbers) {
		if(numbers == null || numbers.isEmpty()){
			return "";
		}

		return numbers.stream()
				      .sorted()
				      .distinct()
					  .map(String::valueOf)
				      .collect(Collectors.joining(","));
	}
	
	public static LayoutsModel setEstadosAprobacion(LayoutsModel ordersLayoutsCatalogsModel, OrderDTO orderDTO) {
		if (orderDTO.getGrupo().contains("APROBADOR")) {
			if (orderDTO.getGrupo().contains("PROTOTIPOS")) {
				if (orderDTO.getIdEstatus().equals(1L)) {
					if (ordersLayoutsCatalogsModel.getEstadoAprobacion() == null || ordersLayoutsCatalogsModel.getEstadoAprobacion().isEmpty()) {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(String.valueOf("6"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}

					}else {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(ordersLayoutsCatalogsModel.getEstadoAprobacion().concat(",6"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}

					}
				}else if(orderDTO.getIdEstatus().equals(2L)) {
					if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
						ordersLayoutsCatalogsModel.setRechazo(String.valueOf("6"));
					}else {
						ordersLayoutsCatalogsModel.setRechazo(ordersLayoutsCatalogsModel.getRechazo().concat(",6"));

					}
				}
				
				
			}else if (orderDTO.getGrupo().contains("PLATAFORMAS")) {
				if (orderDTO.getIdEstatus().equals(1L)) {
					if (ordersLayoutsCatalogsModel.getEstadoAprobacion() == null || ordersLayoutsCatalogsModel.getEstadoAprobacion().isEmpty()) {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(String.valueOf("3"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}
					}else {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(ordersLayoutsCatalogsModel.getEstadoAprobacion().concat(",3"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}
					}
				}else if(orderDTO.getIdEstatus().equals(2L)) {
					if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
						ordersLayoutsCatalogsModel.setRechazo(String.valueOf("3"));
					}else {
						ordersLayoutsCatalogsModel.setRechazo(ordersLayoutsCatalogsModel.getRechazo().concat(",3"));

					}
				}
			}else if (orderDTO.getGrupo().contains("GUIAS")) {
				if (orderDTO.getIdEstatus().equals(1L)) {
					if (ordersLayoutsCatalogsModel.getEstadoAprobacion() == null || ordersLayoutsCatalogsModel.getEstadoAprobacion().isEmpty()) {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(String.valueOf("5"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}
					}else {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(ordersLayoutsCatalogsModel.getEstadoAprobacion().concat(",5"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}
					}
				}else if(orderDTO.getIdEstatus().equals(2L)) {
					if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
						ordersLayoutsCatalogsModel.setRechazo(String.valueOf("5"));
					}else {
						ordersLayoutsCatalogsModel.setRechazo(ordersLayoutsCatalogsModel.getRechazo().concat(",5"));

					}
				}
			}else if (orderDTO.getGrupo().contains("TELECOMUNICACIONES")) {
				if (orderDTO.getIdEstatus().equals(1L)) {
					if (ordersLayoutsCatalogsModel.getEstadoAprobacion() == null || ordersLayoutsCatalogsModel.getEstadoAprobacion().isEmpty()) {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(String.valueOf("4"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}
					}else {
						ordersLayoutsCatalogsModel.setEstadoAprobacion(ordersLayoutsCatalogsModel.getEstadoAprobacion().concat(",4"));
						if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}else {
							ordersLayoutsCatalogsModel.setRechazo(null);
						}
					}
				}else if(orderDTO.getIdEstatus().equals(2L)) {
					if (ordersLayoutsCatalogsModel.getRechazo() == null || ordersLayoutsCatalogsModel.getRechazo().isEmpty()) {
						ordersLayoutsCatalogsModel.setRechazo(String.valueOf("4"));
					}else {
						ordersLayoutsCatalogsModel.setRechazo(ordersLayoutsCatalogsModel.getRechazo().concat(",4"));

					}
				}
			}
			
			
		}
		return ordersLayoutsCatalogsModel;
	}

}

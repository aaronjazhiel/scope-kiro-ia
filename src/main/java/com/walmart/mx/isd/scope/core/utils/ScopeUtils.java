package com.walmart.mx.isd.scope.core.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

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
}

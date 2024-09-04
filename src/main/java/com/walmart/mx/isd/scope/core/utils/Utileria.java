package com.walmart.mx.isd.scope.core.utils;

import com.walmart.mx.isd.scope.core.dto.CatalogType;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.GrupoModel;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.repositories.EstatusRepository;
import com.walmart.mx.isd.scope.core.repositories.FormatosNegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.GrupoRepository;
import com.walmart.mx.isd.scope.core.repositories.NegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.response.ResponseFileAdmin;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class Utileria {

    @Autowired
    EstatusRepository estatusRepository;
    @Autowired
    PrototipoRepository prototipoRepository;
    @Autowired
    NegocioRepository negocioRepository;
    @Autowired
    FormatosNegocioRepository formatosNegocioRepository;

    private Map<CatalogType, Map<String, String>> mapCatalog = new HashMap<>();


    @Autowired
    GrupoRepository grupoRepository;

    Map<String, String> mapa = new HashMap<>();


    public void getEstadoLayous() {
        List<EstatusModel> responseCatMessage = estatusRepository.findAll();
        if (responseCatMessage != null && !responseCatMessage.isEmpty()) {
            mapCatalog.put(CatalogType.LAYOUTS, responseCatMessage.stream().collect(Collectors.toMap(x -> x.getIdEstatus().toString(), x -> x.getDescEstatus())));
        } else {
            log.warn("CATALOGO VACIO: [{}]", CatalogType.LAYOUTS);
        }


    }

    public void getCatPrototipo() {
        List<PrototipoModelo> response = prototipoRepository.findAll();
        if (response != null && !response.isEmpty()) {
            mapCatalog.put(CatalogType.PROTOTIPOS, response.stream().collect(Collectors.toMap(x -> Long.toString(x.getIdPrototipo()), x -> x.getDescPrototipo())));
        } else {
            log.warn("CATALOGO VACIO: [{}]", CatalogType.PROTOTIPOS);
        }
    }

    public void getCatFormato() {
        List<FormatoNegocioModel> response = formatosNegocioRepository.findAll();
        if (response != null && !response.isEmpty()) {
            mapCatalog.put(CatalogType.FORMATOS, response.stream().collect(Collectors.toMap(x -> Long.toString(x.getIdFormato()), x -> x.getDescFormato())));
        } else {
            log.warn("CATALOGO VACIO: [{}]", CatalogType.FORMATOS);
        }
    }

    public void getCatNegocio() {
        List<NegocioModel> response = negocioRepository.findAll();
        if (response != null && !response.isEmpty()) {
            mapCatalog.put(CatalogType.NEGOCIOS, response.stream().collect(Collectors.toMap(x -> Long.toString(x.getIdNegocio()), x -> x.getDescNegocio())));
        } else {
            log.warn("CATALOGO VACIO: [{}]", CatalogType.NEGOCIOS);
        }



    }

    public String recoveryFormatos(String clave) {
        String valor = null;
        try {
            valor = this.recoveryCatalogs(CatalogType.FORMATOS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }


    public String recoveryNegocios(String clave) {
        String valor = null;
        try {
            valor = this.recoveryCatalogs(CatalogType.NEGOCIOS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }

    public String recoveryPrototipos(String clave) {
        String valor = null;
        try {
            valor = this.recoveryCatalogs(CatalogType.PROTOTIPOS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }

    public String recoveryCatalogs(String clave) {
        String valor = null;
        try {
            valor = this.recoveryCatalogs(CatalogType.LAYOUTS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }

    public String recoveryCatalogs(CatalogType catalogType, String clave) throws Exception {
        Map<String, String> mapCatalogData = (Map) this.mapCatalog.get(catalogType);
        if (mapCatalogData == null) {

            if (mapCatalogData == null) {
                throw new Exception("Catalogo Mensaje   No Encontrado: " + catalogType);
            }
        }
        String valor = (String) mapCatalogData.get(clave);
        if (valor == null) {
            if (valor == null) {
                throw new Exception("Clave de Mensaje No Encontrada: " + catalogType);
            }
        }

        return valor;
    }

    public static boolean isGreaterThanZero(Long i) {
        return i != null && i >= 0;
    }

    public static boolean isNotBlankString(String string) {
        return string != null && !string.isEmpty();
    }

    public void LoadCatalogoGrupo() {
        if (mapa.isEmpty()) {
            log.info("LoadCatalogoGrupo:{} se inicia la carga de catalogo :");

            List<GrupoModel> responseGrupo = grupoRepository.findAll();
            responseGrupo.forEach(elt -> {
                if (elt.getClave() != null && !elt.getClave().isEmpty()) {
                    String[] valores = (elt.getClave().split(","));
                    if (valores.length > 1) {
                        for (String valor : valores) {
                            mapa.put(valor, elt.getDescGrupo());
                        }
                    } else {
                        mapa.put(elt.getClave(), elt.getDescGrupo());
                    }
                }
            });

        }

    }

    public List<String> getCatGrupo(List<String> groups) {
        List<String> grupos = null;
        if (mapa.size() > 0) {
            grupos = new ArrayList<>();
            for (String str : groups) {
                if (!str.isEmpty()) {
                    str.trim();
                    if (mapa.containsKey(str)) {
                        grupos.add(mapa.get(str));
                    }
                }
            }
        }
        grupos = grupos.stream().distinct().collect(Collectors.toList());
        GrupoModel valor = this.obtenerGrupoPrincipal(grupos);
        grupos.clear();
        grupos.add(valor.getDescGrupo());
        return grupos;
    }

    public GrupoModel obtenerGrupoPrincipal(List<String> nombresDeGrupos) {
        // Obtener los grupos de la base de datos que coinciden con los nombres de la lista
        List<GrupoModel> grupos = grupoRepository.findByDescGrupoIn(nombresDeGrupos);

        // Mapear los grupos a un Map con el nombre del grupo como clave y el objeto Grupo como valor
        Map<String, GrupoModel> grupoMap = grupos.stream()
                .collect(Collectors.toMap(GrupoModel::getDescGrupo, Function.identity()));

        // Filtrar y encontrar el grupo con la prioridad más baja
        return nombresDeGrupos.stream()
                .map(grupoMap::get)
                .filter(java.util.Objects::nonNull)
                .min(Comparator.comparingInt(GrupoModel::getPrioridad))
                .orElse(null);  // Devuelve null si no hay coincidencias
    }
    public Pageable getPage(PageParams pageParams) {
        Integer pageNumber = (pageParams.getPageNumber() != null) ? pageParams.getPageNumber() : 0;
        Integer pageSize = (pageParams.getPageSize() != null) ? pageParams.getPageSize() : 20;
        String direccion = (pageParams.getSortDir() != null) ? pageParams.getSortDir() : "DESC";


        Sort sort = Sort.by(Sort.Direction.fromString(direccion), pageParams.getSort());

        pageParams.setPageNumber(pageNumber);
        pageParams.setPageSize(pageSize);
        Pageable page = PageRequest.of(pageNumber, pageSize, sort);
        return page;
    }

    @SneakyThrows
    public boolean isValidFile(String fileName) {
        boolean response = false;

        List<String> validExtensions = Arrays.asList(".pdf", ".cad", ".dxf", ".dwg");
        if (fileName != null && !fileName.isEmpty()) {
            response = validExtensions.stream()
                    .anyMatch(fileName.toLowerCase()::endsWith);
            if (!response) {
                log.error(" Extension del documento no valida:{}", fileName);
                throw new Exception("Extension del documento no valida ");
            }
        } else {
            log.error(" Extension del documento no valida");
            throw new Exception("nombre del documento no valido ");
        }


        return response;
    }

    public <T> ResponseFileAdmin generateExcel(List<T> models) throws IOException {
        ResponseFileAdmin response= new ResponseFileAdmin();
        if (models == null || models.isEmpty()) {
            throw new IllegalArgumentException("No data available.");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Class<?> clazz = models.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();
            String nombre="Catalogo de " + clazz.getSimpleName();

            List<Field> filteredFields = new ArrayList<>();
            for (Field field : fields) {
                // Excluir campos que no son primitivos ni String (esto excluye asociaciones)
                if (field.getType().isPrimitive() || field.getType().equals(String.class)) {
                    filteredFields.add(field);
                }
            }
            Sheet sheet = workbook.createSheet(nombre);
            CellStyle titleStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 14);
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Crear fila de título
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Catalogo de " + clazz.getSimpleName());
            titleCell.setCellStyle(titleStyle);

            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, filteredFields.size() - 1));

            // Crear estilo para el encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // Crear fila de encabezado
            Row headerRow = sheet.createRow(1);
            for (int i = 0; i < filteredFields.size(); i++) {
                filteredFields.get(i).setAccessible(true);
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(filteredFields.get(i).getName());
                cell.setCellStyle(headerStyle);
            }

            // Crear estilos alternos para las filas
            CellStyle shadedStyle = workbook.createCellStyle();
            shadedStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            shadedStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            shadedStyle.setBorderBottom(BorderStyle.THIN);
            shadedStyle.setBorderTop(BorderStyle.THIN);
            shadedStyle.setBorderLeft(BorderStyle.THIN);
            shadedStyle.setBorderRight(BorderStyle.THIN);

            CellStyle unshadedStyle = workbook.createCellStyle();
            unshadedStyle.setBorderBottom(BorderStyle.THIN);
            unshadedStyle.setBorderTop(BorderStyle.THIN);
            unshadedStyle.setBorderLeft(BorderStyle.THIN);
            unshadedStyle.setBorderRight(BorderStyle.THIN);

            int rowIndex = 2; // Comienza en la tercera fila porque ya se crearon la de título y encabezado
            for (T model : models) {
                Row dataRow = sheet.createRow(rowIndex++);
                for (int i = 0; i < filteredFields.size(); i++) {
                    Cell cell = dataRow.createCell(i);
                    try {
                        Object value = filteredFields.get(i).get(model);
                        cell.setCellValue(value != null ? value.toString() : "null");
                        cell.setCellStyle(unshadedStyle);
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }

            // Ajuste de ancho de columnas
            for (int i = 0; i < filteredFields.size(); i++) {
                sheet.autoSizeColumn(i);
            }

            // Escribir en un ByteArrayOutputStream para devolver como byte[]
            try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                workbook.write(out);
                response.setNombre(nombre);
                response.setFile(out.toByteArray());
                return response;
            }
        }
    }

    public ResponseEntity<InputStreamResource> generateScope() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("ScopeSistema");

        // Crear estilos para encabezados
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);

        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        // Encabezado
        Row headerRow = sheet.createRow(0);
        String[] headers = {"PLATAFORMA", "TIPO", "UBICACIÓN", "IMAGEN / CONFIGURACIÓN", "OPCIÓN", "MODELO / NÚMERO DE PARTE", "RESPONSABLE TI", "PROVEEDOR", "DESCRIPCIÓN", "CANTIDAD DE DISPOSITIVOS", "FECHA DE MODIFICACION"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Ajustar ancho de columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Aquí puedes agregar más filas y celdas según necesites.

        // Guardar el archivo en un ByteArrayOutputStream
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        // Crear la respuesta como un archivo descargable
        InputStreamResource resource = new InputStreamResource(new ByteArrayInputStream(out.toByteArray()));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=archivo.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(resource);
    }
}
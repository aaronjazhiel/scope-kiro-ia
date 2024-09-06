package com.walmart.mx.isd.scope.core.utils;

import com.walmart.mx.isd.scope.core.dto.CatalogType;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.GrupoModel;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.repositories.EstatusRepository;
import com.walmart.mx.isd.scope.core.repositories.FormatosNegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.GrupoRepository;
import com.walmart.mx.isd.scope.core.repositories.NegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.response.ResponseFileAdmin;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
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
/*
    public <T> ResponseFileAdmin generateExcel(List<T> models) throws IOException {



        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] fontNames = ge.getAvailableFontFamilyNames();
        log.info(":fontNames{}",fontNames);

        if(fontNames==null){
            log.info(":no tiene fontName:{}");
        }else{
            for (String fontName : fontNames) {
                log.info(":fontName:{}",fontName);
                System.out.println(fontName);
            }
        }




        ResponseFileAdmin response = new ResponseFileAdmin();
        if (models == null || models.isEmpty()) {
            throw new IllegalArgumentException("No data available.");
        }

        try (Workbook workbook = new XSSFWorkbook()){
            Class<?> clazz = models.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();
            String nombre = "Catalogo de " + clazz.getSimpleName();

            List<Field> filteredFields = new ArrayList<>();
            for (Field field : fields) {
                // Excluir campos que no son primitivos ni String (esto excluye asociaciones)
                if (field.getType().isPrimitive() || field.getType().equals(String.class)) {
                    filteredFields.add(field);
                }
            }
            Sheet sheet = workbook.createSheet(nombre);



            Font font = workbook.createFont();
            font.setFontName("ScanSerif");
            font.setFontHeightInPoints((short) 12);  // Tamaño de la fuente
            font.setBold(true);  // Op

            CellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setFont(font);

            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Crear fila de título
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Catalogo de " + clazz.getSimpleName());
            titleCell.setCellStyle(titleStyle);

            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, filteredFields.size() - 1));

            // Crear estilo para el encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(font);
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

            CellStyle unshadedStyle = workbook.createCellStyle();
            unshadedStyle.setFont(font);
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
                response.setFile(out);
                return response;
            }
        }
    }

 */

    public  <T> byte[]  generateScope(List<ScCatalogosAdministracionModel> models) throws IOException, BusinessException {

        Workbook workbook = new XSSFWorkbook();
        Class<?> clazz = models.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();
        // Crear una hoja
        Sheet sheet = workbook.createSheet("SISTEMA SCOPE ");



        FileInputStream imageStream = new FileInputStream("resources/walmartGlobalTech.jpg");

        byte[] bytes = IOUtils.toByteArray(imageStream);
        int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
        imageStream.close();

        // Crear el objeto de dibujo
        Drawing<?> drawing = sheet.createDrawingPatriarch();
        CreationHelper helper = workbook.getCreationHelper();

        // Definir el ancla para las imágenes en las filas 1 a 3 de la columna C

        // Ancla para cada imagen
        ClientAnchor anchor = helper.createClientAnchor();
        anchor.setCol1(2); // Columna C (0-based index)
        anchor.setRow1(3); // Filas 1 a 3 (0-based index)
        double widthInPoints = 5 * 28.35; // Ancho en puntos
        double heightInPoints = 3 * 28.35; // Alto en puntos

        // Establecer el tamaño de la imagen
        anchor.setDx1(0);
        anchor.setDy1(0);
        anchor.setDx2((int) widthInPoints);
        anchor.setDy2((int) heightInPoints);

        // Insertar la imagen
        drawing.createPicture(anchor, pictureIdx);





        Row headerRow = sheet.createRow(3);
        String[] headers = {"PLATAFORMA", "TIPO", "UBICACIÓN", "IMAGEN / CONFIGURACIÓN", "OPCIÓN", "MODELO / NÚMERO DE PARTE", "RESPONSABLE TI", "PROVEEDOR", "DESCRIPCIÓN", "CANTIDAD DE DISPOSITIVOS", "FECHA DE MODIFICACION"};

        CellStyle blueStyle = createHeaderStyle(workbook, IndexedColors.ROYAL_BLUE.index);
        CellStyle grayStyle = createHeaderStyle(workbook, IndexedColors.GREY_50_PERCENT.getIndex());

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            if(i==0||i==1||i==4||i==6||i==7 ){
                cell.setCellStyle(blueStyle);
            }else{
                cell.setCellStyle(grayStyle);
            }
        }


        // Crear la fila 3 (índice 2 ya que las filas comienzan en 0)
        Row rowFecha = sheet.createRow(2); // Fila 3
        Cell cell = rowFecha.createCell(0);
        cell.setCellValue(this.fechaModificacion());

        // Establecer el estilo de la celda con formato de fecha (día mes año)
        CellStyle dateCellStyle = workbook.createCellStyle();
        CreationHelper createHelper = workbook.getCreationHelper();
        dateCellStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));


        // Rellenar las filas con los datos de la lista
        int rowNum = 4;
        for (ScCatalogosAdministracionModel persona : models) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(persona.getEquipo());
            row.createCell(1).setCellValue(persona.getTipo());
            row.createCell(2).setCellValue(persona.getUbicacion());
            row.createCell(3).setCellValue(persona.getImagenConfiguracion());
            row.createCell(4).setCellValue(persona.getOpcion());
            row.createCell(5).setCellValue(persona.getModeloNumeroParte());
            row.createCell(6).setCellValue(persona.getResponsableIt());
            row.createCell(7).setCellValue(persona.getProveedor());
            row.createCell(8).setCellValue(persona.getDescripcion());
            row.createCell(9).setCellValue(persona.getCantidadDispositivo());
            Cell dateCell = row.createCell(10);
            dateCell.setCellValue(persona.getUltimaModificacion());
            dateCell.setCellStyle(dateCellStyle);

        }

        // Ajustar las columnas al tamaño del contenido
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Escribir el archivo Excel en un ByteArrayOutputStream
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();
        return outputStream.toByteArray();
    }



    private static CellStyle createHeaderStyle(Workbook workbook, short backgroundColor) {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(backgroundColor);
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Crear la fuente con color blanco
        Font font = workbook.createFont();
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);

        return style;
    }

    public String fechaModificacion(){
        LocalDate currentDate = LocalDate.now();
        String month = currentDate.getMonth().getDisplayName(TextStyle.FULL, new Locale("es", "ES"));
        int year = currentDate.getYear();

        // Texto con la fecha de modificación
        String fechaModificacion = "Fecha Modificación: " + capitalize(month) + ", " + year;
        return  fechaModificacion;
    }
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }


    public <T> ByteArrayInputStream generateExcelWithScanSerif(List<T> models) throws IOException {
        if (models == null || models.isEmpty()) {
            throw new IllegalArgumentException("No data available.");
        }
        try (Workbook workbook = new XSSFWorkbook();ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Class<?> clazz = models.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();
            String nombre = "Catalogo de " + clazz.getSimpleName();
            Sheet sheet = workbook.createSheet(nombre);

            List<Field> filteredFields = new ArrayList<>();
            for (Field field : fields) {
                // Excluir campos que no son primitivos ni String (esto excluye asociaciones)
                if (field.getType().isPrimitive() || field.getType().equals(String.class)) {
                    filteredFields.add(field);
                }
            }


            // Crear fila de título
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Catalogo de " + clazz.getSimpleName());


            Font font = workbook.createFont();
            font.setFontName("ScanSerif");
            font.setFontHeightInPoints((short) 12);  // Tamaño de la fuente

            CellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setFont(font);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);


            titleCell.setCellStyle(titleStyle);

            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, filteredFields.size() - 1));

            Row headerRow = sheet.createRow(1);
            for (int i = 0; i < filteredFields.size(); i++) {
                filteredFields.get(i).setAccessible(true);
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(filteredFields.get(i).getName());
                cell.setCellStyle(titleStyle);
            }

            int rowIndex = 2; // Comienza en la tercera fila porque ya se crearon la de título y encabezado
            for (T model : models) {
                Row dataRow = sheet.createRow(rowIndex++);
                for (int i = 0; i < filteredFields.size(); i++) {
                    Cell cell = dataRow.createCell(i);
                    try {
                        Object value = filteredFields.get(i).get(model);
                        cell.setCellValue(value != null ? value.toString() : "null");
                        cell.setCellStyle(titleStyle);
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }


            // Ajuste de ancho de columnas
            for (int i = 0; i < filteredFields.size(); i++) {
                sheet.autoSizeColumn(i);
            }

         ;



/*
            // Crear estilo para el encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(font);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // Crear fila de encabezado

            CellStyle unshadedStyle = workbook.createCellStyle();
            unshadedStyle.setFont(font);
            unshadedStyle.setBorderBottom(BorderStyle.THIN);
            unshadedStyle.setBorderTop(BorderStyle.THIN);
            unshadedStyle.setBorderLeft(BorderStyle.THIN);
            unshadedStyle.setBorderRight(BorderStyle.THIN);




 */
            workbook.write(out);

            return new ByteArrayInputStream(out.toByteArray());
        }
    }

}
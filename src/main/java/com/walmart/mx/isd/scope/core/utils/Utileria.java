package com.walmart.mx.isd.scope.core.utils;

import com.walmart.mx.isd.scope.core.dto.CatalogType;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.ScopeRequest;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.EstatusModel;
import com.walmart.mx.isd.scope.core.model.FormatoNegocioModel;
import com.walmart.mx.isd.scope.core.model.GrupoModel;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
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
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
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

    public String getCatGrupo(List<String> groups) {
        String grupo ="";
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

        if (valor!=null){
            grupo=valor.getDescGrupo();
        }
        return grupo;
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

    public <T> ResponseFileAdmin generateExcel(List<T> models,String nombre) throws IOException {
        ResponseFileAdmin response = new ResponseFileAdmin();
        if (models == null || models.isEmpty()) {
            throw new IllegalArgumentException("No data available.");
        }

        try (Workbook workbook = new XSSFWorkbook()){
            Class<?> clazz = models.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();
            nombre = "CATALOGO " + nombre;

            List<Field> filteredFields = new ArrayList<>();
            for (Field field : fields) {
                // Excluir campos que no son primitivos ni String (esto excluye asociaciones)
                if (field.getType().isPrimitive() || field.getType().equals(String.class)) {
                    filteredFields.add(field);
                }
            }

            Sheet sheet = workbook.createSheet(nombre);
            InputStream imagen = this.obtenerImagenes(4);

            byte[] bytes = IOUtils.toByteArray(imagen);
            int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
            imagen.close();

            // Crear el objeto de dibujo
            Drawing<?> drawing = sheet.createDrawingPatriarch();
            CreationHelper helper = workbook.getCreationHelper();

            // Ancla para cada imagen
            ClientAnchor anchor = helper.createClientAnchor();
            anchor.setCol1(2); // Columna C (0-based index)
            anchor.setRow1(4); // Filas 1 a 3 (0-based index)
            double widthInPoints = 8 * 28.35; // Ancho en puntos
            double heightInPoints = 4 * 28.35; // Alto en puntos

            // Establecer el tamaño de la imagen
            anchor.setDx1(0);
            anchor.setDy1(0);
            anchor.setDx2((int) widthInPoints);
            anchor.setDy2((int) heightInPoints);

            // Insertar la imagen
            drawing.createPicture(anchor, pictureIdx);
            Font fontTitle = workbook.createFont();
            fontTitle.setFontName("Calibri");
            fontTitle.setFontHeightInPoints((short) 19); // Tamaño de fuente más grande
            fontTitle.setBold(true); // Negrita
            fontTitle.setColor(IndexedColors.BLUE_GREY.getIndex());

            CellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setAlignment(HorizontalAlignment.CENTER);
            titleStyle.setFont(fontTitle);

            // Crear fila de título
            Row titleRow = sheet.createRow(5);
            titleRow.setHeightInPoints(30);
            Cell titleCell = titleRow.createCell(5);
            titleCell.setCellValue(nombre);
            titleCell.setCellStyle(titleStyle);

            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, filteredFields.size() - 1));

            XSSFColor color = new XSSFColor(new java.awt.Color(0, 103, 160), new DefaultIndexedColorMap()); // Color RGB
            CellStyle blueStyle = createHeaderStyle(workbook, color);

            // Crear fila de encabezado
            Row headerRow = sheet.createRow(6);
            for (int i = 0; i < filteredFields.size(); i++) {
                filteredFields.get(i).setAccessible(true);
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(filteredFields.get(i).getName().toUpperCase());
                cell.setCellStyle(blueStyle);
                sheet.setColumnWidth(i, 20 * 256);
            }

            CellStyle unshadedStyle = workbook.createCellStyle();
            Font FontDetalle = workbook.createFont();
            FontDetalle.setFontName("Calibri");
            FontDetalle.setBold(false);
            FontDetalle.setFontHeightInPoints((short) 10);
            unshadedStyle.setFont(FontDetalle);
            unshadedStyle.setBorderBottom(BorderStyle.THIN);
            unshadedStyle.setBorderTop(BorderStyle.THIN);
            unshadedStyle.setBorderLeft(BorderStyle.THIN);
            unshadedStyle.setBorderRight(BorderStyle.THIN);

            int rowIndex = 7; // Comienza en la tercera fila porque ya se crearon la de título y encabezado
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


            // Escribir en un ByteArrayOutputStream para devolver como byte[]
            try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                workbook.write(out);
                response.setNombre(nombre);
                response.setFile(out.toByteArray());
                return response;
            }
        }
    }



    public  <T> byte[]  generateScope(ScopeRequest scopeRequest) throws IOException, BusinessException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(" SCOPE SISTEMA ");
        TipoScopeRequest responseInfo = this.obtenerInfoSistema(scopeRequest.getIdFormato(),workbook,sheet);
        Row TitleRow = sheet.createRow(0);
        TitleRow.setHeightInPoints(62); // Es
        Row AprobadorRow = sheet.createRow(1);
        Row operadoRow = sheet.createRow(2);


        for (int i = 0; i <= 10; i++) {
            Cell cell = TitleRow.createCell(i);
            cell.setCellStyle(AssignStyleDinamc(workbook,true,14,responseInfo.getColor(),true,IndexedColors.WHITE.getIndex(),false,false));
            if (i==6){

                LocalDate currentDate = LocalDate.now();
                int year = currentDate.getYear();
                sheet.addMergedRegion(new CellRangeAddress(0, 0, 6, 10));
                cell.setCellValue("FORMATO SCOPE PARA LA TIENDA SCOPE SISTEMAS "+scopeRequest.getDescNegocio()+"  EMISION "+year );
                Cell cellAprobador = AprobadorRow.createCell(i);
                cellAprobador.setCellValue("Aprobador : "+scopeRequest.getUsuarioPropietario() );
                cellAprobador.setCellStyle(AssignStyleDinamc(workbook,true,13,responseInfo.getColor(),false,IndexedColors.BLACK.getIndex(),false,false));
                cellAprobador = AprobadorRow.createCell(i+3);
                cellAprobador.setCellValue("Fecha : "+currentDate);
                cellAprobador.setCellStyle(AssignStyleDinamc(workbook,true,13,responseInfo.getColor(),false,IndexedColors.BLACK.getIndex(),false,false));
                Cell cellOperador = operadoRow.createCell(i);
                cellOperador.setCellValue("Autorizado: : "+scopeRequest.getUsuarioPropietario() );
                cellOperador.setCellStyle(AssignStyleDinamc(workbook,true,13,responseInfo.getColor(),false,IndexedColors.BLACK.getIndex(),false,false));
                cell.setCellStyle(AssignStyleDinamc(workbook,true,14,responseInfo.getColor(),true,IndexedColors.WHITE.getIndex(),false,false));
            }
        }
        Row  headerRow = sheet.createRow(3);
        headerRow.setHeightInPoints(60); // Es
        String[] headers = {"PLATAFORMA", "TIPO", "UBICACIÓN", "IMAGEN / CONFIGURACIÓN", "OPCIÓN", "MODELO / NÚMERO DE PARTE", "RESPONSABLE TI", "PROVEEDOR", "DESCRIPCIÓN", "CANTIDAD DE DISPOSITIVOS", "FECHA DE MODIFICACION"};
        XSSFColor color = new XSSFColor(new Color(193, 188, 186), new DefaultIndexedColorMap()); // Color RGB

        for (int i = 0; i < headers.length; i++) {
            int columnWidth;
            columnWidth =Math.min((headers[i].length()+6) * 256, 255 * 256);

            if(i==0||i==1){
                columnWidth =Math.min((headers[9].length()+6) * 256, 255 * 256);
            }
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            sheet.setColumnWidth(i, columnWidth);
            cell.setCellStyle(AssignStyleDinamc(workbook,true,11,color,true,IndexedColors.BLACK1.getIndex(),false,false));
        }

        sheet.setAutoFilter(CellRangeAddress.valueOf("A4:K4"));

        // Rellenar las filas con los datos de la lista
        int lastRowIndex = 0;
        int rowNum = 4;
        CellStyle estiloCuepro= AssignStyleDinamc(workbook,false,11,color,false,IndexedColors.BLACK1.getIndex(),false,true);

        for (int i = 0, modelsSize = scopeRequest.getCatalogo().size(); i < modelsSize; i++) {
            ScCatalogosAdministracionModel persona = scopeRequest.getCatalogo().get(i);
            Row row = sheet.createRow(rowNum++);
            Cell cel;
            cel = row.createCell(0);
            cel.setCellValue(persona.getEquipo());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(1);
            cel.setCellValue(persona.getTipo());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(2);
            cel.setCellValue(persona.getUbicacion());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(3);
            cel.setCellValue(persona.getImagenConfiguracion());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(4);
            cel.setCellValue(persona.getOpcion());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(5);
            cel.setCellValue(persona.getModeloNumeroParte());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(6);
            cel.setCellValue(persona.getResponsableIt());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(7);
            cel.setCellValue(persona.getProveedor());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(8);
            cel.setCellValue(persona.getDescripcion());
            cel.setCellStyle(estiloCuepro);
            cel = row.createCell(9);
            cel.setCellValue(persona.getCantidadDispositivo());
            cel.setCellStyle(estiloCuepro);
            Cell dateCell = row.createCell(10);
            dateCell.setCellValue(persona.getUltimaModificacion());
            dateCell.setCellStyle(stileDate(workbook,IndexedColors.BLACK1.getIndex(),false,11));

            lastRowIndex = i;  // Almacenar el índice de la última fila
            row.setHeightInPoints(34); // Es

        }

        Row titleFoot = sheet.createRow(lastRowIndex+6);
        titleFoot.setHeightInPoints(42); // Es

        for (int i = 0; i <= 10; i++) {
            Cell cellFoot = titleFoot.createCell(i);
            cellFoot.setCellStyle(AssignStyleDinamc(workbook,true,14,responseInfo.getColor(),true,IndexedColors.WHITE.getIndex(),false,false));
        }

        Row comentTitle = sheet.createRow(lastRowIndex+8);
        Cell celComentario = comentTitle.createCell(5);
        celComentario.setCellValue("Comentarios del aprobador");
        celComentario.setCellStyle(AssignStyleDinamc(workbook,true,15,responseInfo.getColor(),false,IndexedColors.BLACK.getIndex(),true,false));


        rowNum=lastRowIndex+10;
        for (int i = 0, modelsSize = scopeRequest.getComentarios().size(); i < modelsSize; i++) {
            ScHistorialComentario persona =  scopeRequest.getComentarios().get(i);
            Row detalleComent = sheet.createRow(rowNum++);
            Cell cell = detalleComent.createCell(2);
            cell.setCellValue(persona.getUsuario());
            cell.setCellStyle(AssignStyleDinamc(workbook,false,12,responseInfo.getColor(),false,IndexedColors.BLACK.getIndex(),false,false));
            cell = detalleComent.createCell(4);
            cell.setCellValue(persona.getComentario());
            cell.setCellStyle(AssignStyleDinamc(workbook,false,12,responseInfo.getColor(),false,IndexedColors.BLACK.getIndex(),false,false));
            cell = detalleComent.createCell(8);
            cell.setCellValue(persona.getFechaComentario());
            cell.setCellStyle(stileDate(workbook,IndexedColors.BLACK1.getIndex(),false,11));

        }

        sheet.createFreezePane(1, 0); // Fija la primera columna

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();
        return outputStream.toByteArray();
    }

    private static CellStyle stileDate(Workbook workbook,short colorTexto, Boolean bold,Integer tamanio){
        CellStyle style = workbook.createCellStyle();

        CreationHelper createHelper = workbook.getCreationHelper();
        style.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER); // Centrar horizontalmente
        style.setVerticalAlignment(VerticalAlignment.CENTER); // C

        Font font = workbook.createFont();
        font.setColor(colorTexto);
        font.setFontHeightInPoints((short)+tamanio);
        font.setBold(bold);
        style.setFont(font);
        return style;

    }
    private static CellStyle createHeaderStyle(Workbook workbook, XSSFColor backgroundColor) {
        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(backgroundColor);
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER); // Centrar horizontalmente
        style.setVerticalAlignment(VerticalAlignment.CENTER); // C

        // Crear la fuente con color blanco
        Font font = workbook.createFont();
        font.setColor(IndexedColors.WHITE.getIndex());
        font.setFontHeightInPoints((short) 12);
        font.setBold(false);
        style.setFont(font);


        return style;
    }
    private static CellStyle AssignStyleDinamc(Workbook workbook, Boolean bold,Integer tamanio, XSSFColor backgroundColor,Boolean colorSombreado,short colorTexto,Boolean linea,Boolean bordes) {
        CellStyle style = workbook.createCellStyle();

        if(bordes.booleanValue()==true){
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
        }
        if (linea.booleanValue()==true){
            style.setBorderBottom(BorderStyle.THICK); // Línea gruesa
            style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        }


        if(colorSombreado.booleanValue()==true){
            style.setFillForegroundColor(backgroundColor);
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        }
        style.setAlignment(HorizontalAlignment.CENTER); // Centrar horizontalmente
        style.setVerticalAlignment(VerticalAlignment.CENTER); // C

        Font font = workbook.createFont();
        font.setColor(colorTexto);
        font.setFontHeightInPoints((short)+tamanio);
        font.setBold(bold);
        style.setFont(font);
        return style;
    }
    public String fechaModificacion(){
        LocalDate currentDate = LocalDate.now();
        String month = currentDate.getMonth().getDisplayName(TextStyle.FULL, new Locale("es", "ES"));
        int year = currentDate.getYear();

        String fechaModificacion = "Ultima Modificación: " + capitalize(month) + ", " + year;
        return  fechaModificacion;
    }
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    private InputStream obtenerImagenes(Integer tipo) throws FileNotFoundException {
        ClassLoader classLoader = Utileria.class.getClassLoader();

        InputStream logoPrincipal= null;

        switch (tipo) {
            case 4:
                logoPrincipal = classLoader.getResourceAsStream("imagenes/walmartGlobalTech.jpg"); //ñpgp globalTech
                return logoPrincipal;
        }
        return logoPrincipal;
    }
    private TipoScopeRequest obtenerInfoSistema(Integer idFormato,Workbook workbook,Sheet sheet) throws IOException {
        log.info("obtenerInfoSistema:  idFormato:{}",idFormato);
        TipoScopeRequest tipoScopeRequest = new TipoScopeRequest();
        ClassLoader classLoader = Utileria.class.getClassLoader();
        String logoPrincipal = "";
        XSSFColor  color=null;
        switch (idFormato) {
            case 0:  //  walmart
                color = new XSSFColor(new Color(26, 117, 207), new DefaultIndexedColorMap()); // Color RGB
                logoPrincipal ="imagenes/walmart.png";
                break;
            case 1: //walmart expres
                color = new XSSFColor(new Color(106, 191, 75), new DefaultIndexedColorMap()); // Color RGB
                logoPrincipal ="imagenes/logoExpress.png";
                break;

            case 2:
            case 3:
            case 4:
                color = new XSSFColor(new Color(44, 152, 29), new DefaultIndexedColorMap()); // Color RGB
                logoPrincipal = "imagenes/bodegaAurera.png";
                break;
            case 5:
                color = new XSSFColor(new Color(0, 103, 160), new DefaultIndexedColorMap()); // Color RGB
                logoPrincipal = "imagenes/sams.png";
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + idFormato);
        }

        byte[] bytes = IOUtils.toByteArray(classLoader.getResourceAsStream(logoPrincipal));
        int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);

        Drawing<?> drawing = sheet.createDrawingPatriarch();
        CreationHelper helper = workbook.getCreationHelper();
        // Ancla para cada imagen
        ClientAnchor anchor = helper.createClientAnchor();
        anchor.setCol1(0); // Columna 1 (0 indexado)
        anchor.setCol2(2); // Columna 2// Columna C (0-based index)
        anchor.setRow1(1); // Filas 1 a 3 (0-based index)
        double widthInPoints = 10 * 50.35; // Ancho en puntos
        double heightInPoints = 2 * 23.35; // Alto en puntos
        anchor.setDx1(0);
        anchor.setDy1(0);
        anchor.setDx2((int) widthInPoints);
        anchor.setDy2((int) heightInPoints);
        drawing.createPicture(anchor, pictureIdx);
        tipoScopeRequest.setColor(color);
        return tipoScopeRequest;
    }

    public String getToken (String token){
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7); // Est
        }
        return  token;
    }


    public String getRol(String grupo) {
        String rol;
        if (grupo.contains("ADMIN")) {
            rol = "administrador";
        } else if (grupo.contains("APROBADOR")) {
            rol = "aprobador";
        } else {
            rol = "operador";
        }
        return  rol;
    }
    public List<Long>ConvertirStringAlist(String datoEntrada){
        //funcion que obtiene  valores divididi por comas y los convierte en una lista de Long
        List<Long> lista = datoEntrada.isEmpty() ?
                Arrays.asList() :
                Arrays.stream( datoEntrada.split(",")).distinct()
                        .map(Long::parseLong) // Convertimos cada String a Long
                        .collect(Collectors.toList());
        return  lista;
    }


    public String getDistinctValues(String datoEntrada){
            Set<String> uniqueValues = new LinkedHashSet<>(Arrays.asList(datoEntrada.split(",")));
            // Unir los valores únicos en una cadena separada por comas
            return uniqueValues.stream().collect(Collectors.joining(", "));
        }

    public static <T> Page<T> paginate(List<T> list, int pageNumber, int pageSize) {
        // Crear el objeto Pageable usando el número de página y el tamaño de página proporcionados
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        // Calcular el índice inicial y final de la sublista
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), list.size());

        // Verificar si los índices están fuera del rango de la lista


        // Crear la sublista correspondiente a la página solicitada
        List<T> paginatedList = list.subList(start, end);

        // Retornar la lista paginada dentro de un objeto PageImpl
        return new PageImpl<>(paginatedList, pageable, list.size());
    }
}

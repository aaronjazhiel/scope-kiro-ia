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
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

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


    public void getEstadoLayous(){
        List<EstatusModel> responseCatMessage = estatusRepository.findAll();
        if (responseCatMessage != null && !responseCatMessage.isEmpty()){
            mapCatalog.put(CatalogType.LAYOUTS, responseCatMessage.stream().collect(Collectors.toMap(x -> x.getIdEstatus().toString(), x -> x.getDescEstatus())));
        }else{
            log.warn("CATALOGO VACIO: [{}]", CatalogType.LAYOUTS);
        }


    }

    public void getCatPrototipo(){
        List<PrototipoModelo> response = prototipoRepository.findAll();
        if (response != null && !response.isEmpty()){
            mapCatalog.put(CatalogType.PROTOTIPOS, response.stream().collect(Collectors.toMap(x -> Long.toString(x.getIdPrototipo()) ,x -> x.getDescPrototipo())));
        }else{
            log.warn("CATALOGO VACIO: [{}]", CatalogType.PROTOTIPOS);
        }
    }

    public void getCatFormato(){
        List<FormatoNegocioModel> response = formatosNegocioRepository.findAll();
        if (response != null && !response.isEmpty()){
            mapCatalog.put(CatalogType.FORMATOS, response.stream().collect(Collectors.toMap(x -> Long.toString(x.getIdFormato()) ,x -> x.getDescFormato())));
        }else{
            log.warn("CATALOGO VACIO: [{}]", CatalogType.FORMATOS);
        }
    }

    public void getCatNegocio(){
        List<NegocioModel> response = negocioRepository.findAll();
        if (response != null && !response.isEmpty()){
            mapCatalog.put(CatalogType.NEGOCIOS, response.stream().collect(Collectors.toMap(x -> Long.toString(x.getIdNegocio()) ,x -> x.getDescNegocio())));
        }else{
            log.warn("CATALOGO VACIO: [{}]", CatalogType.NEGOCIOS);
        }



    }

    public String recoveryFormatos(String clave)  {
        String valor =null;
        try {
            valor =this.recoveryCatalogs(CatalogType.FORMATOS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }


    public String recoveryNegocios(String clave)  {
        String valor =null;
        try {
            valor =this.recoveryCatalogs(CatalogType.NEGOCIOS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }

    public String recoveryPrototipos(String clave)  {
        String valor =null;
        try {
            valor =this.recoveryCatalogs(CatalogType.PROTOTIPOS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }

    public String recoveryCatalogs(String clave)  {
        String valor =null;
        try {
            valor =this.recoveryCatalogs(CatalogType.LAYOUTS, clave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valor;
    }

    public String recoveryCatalogs(CatalogType catalogType, String clave) throws Exception {
        Map<String, String> mapCatalogData = (Map)this.mapCatalog.get(catalogType);
        if (mapCatalogData == null) {

            if (mapCatalogData == null) {
                throw new Exception("Catalogo Mensaje   No Encontrado: " + catalogType);
            }
        }
        String valor = (String)mapCatalogData.get(clave);
        if (valor == null) {
            if (valor == null) {
                throw new Exception("Clave de Mensaje No Encontrada: " + catalogType);
            }
        }

        return valor;
    }

    public static boolean isGreaterThanZero(Long i){
        return i != null && i >= 0;
    }

    public static boolean isNotBlankString(String string) {
        return string != null && !string.isEmpty();
    }

    public void LoadCatalogoGrupo(){
        if(mapa.isEmpty()){
            log.info("LoadCatalogoGrupo:{} se inicia la carga de catalogo :");

            List<GrupoModel> responseGrupo = grupoRepository.findAll();
            responseGrupo.forEach(elt->{
                if (elt.getClave()!=null &&!elt.getClave().isEmpty()){
                    String[] valores = (elt.getClave().split(","));
                    if (valores.length>1){
                        for (String valor : valores) {
                            mapa.put(valor,elt.getDescGrupo());
                        }
                    }else{
                        mapa.put(elt.getClave(),elt.getDescGrupo());
                    }
                }
            });

        }

    }

    public List<String> getCatGrupo(List<String> groups){
        List<String> grupos = null;
        if (mapa.size()>0){
            grupos = new ArrayList<>();
            for (String str : groups) {
                if (!str.isEmpty()){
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
    public Pageable getPage(PageParams pageParams){
        Integer pageNumber = (pageParams.getPageNumber()!=null)?pageParams.getPageNumber():0;
        Integer pageSize = (pageParams.getPageSize()!=null)?pageParams.getPageSize():20;
        String direccion= (pageParams.getSortDir()!=null)?pageParams.getSortDir():"DESC";


        Sort sort = Sort.by(Sort.Direction.fromString(direccion), pageParams.getSort());

        pageParams.setPageNumber(pageNumber);
        pageParams.setPageSize(pageSize);
        Pageable page = PageRequest.of(pageNumber, pageSize, sort);
        return  page;
    }

    @SneakyThrows
    public boolean isValidFile(String fileName)  {
        boolean response = false;

        List<String> validExtensions = Arrays.asList(".pdf", ".cad", ".dxf", ".dwg");
        if(fileName!=null&&!fileName.isEmpty()){
            response = validExtensions.stream()
                    .anyMatch(fileName.toLowerCase()::endsWith);
            if (!response) {
                log.error(" Extension del documento no valida:{}",fileName);
                throw new Exception("Extension del documento no valida " );
            }
        }else{
            log.error(" Extension del documento no valida");
            throw new Exception("nombre del documento no valido " );
        }


        return response;
    }



}
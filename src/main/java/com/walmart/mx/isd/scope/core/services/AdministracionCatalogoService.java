package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.Catalog;
import com.walmart.mx.isd.scope.core.dto.CatalogoRequest;
import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.NegocioModel;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;
import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.repositories.CatalogosRepository;
import com.walmart.mx.isd.scope.core.repositories.NegocioRepository;
import com.walmart.mx.isd.scope.core.repositories.PrototipoRepository;
import com.walmart.mx.isd.scope.core.repositories.TiposRepository;
import com.walmart.mx.isd.scope.core.response.CatalogResponse;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AdministracionCatalogoService {

    private final TiposRepository tiposRepository;
    private final PrototipoRepository prototipoRepository;
    private  final Utileria utileria;
    private final NegocioRepository negocioRepository;
    private final CatalogosRepository catalogosRepository;

    public AdministracionCatalogoService(TiposRepository tiposRepository, PrototipoRepository prototipoRepository, Utileria utileria, NegocioRepository negocioRepository, CatalogosRepository catalogosRepository) {
        this.tiposRepository = tiposRepository;
        this.prototipoRepository = prototipoRepository;
        this.utileria = utileria;
        this.negocioRepository = negocioRepository;
        this.catalogosRepository = catalogosRepository;
    }

    public GenericResponse<Page<Tipos>> getTiposList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            //crear utileria para simplificar codigo
            Pageable page = utileria.getPage(pageParams);
            Page<Tipos> responseBd = tiposRepository.findAll(page);
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }

    //funcion para pa

    public GenericResponse<Integer> mergeTipoEquipos(CatalogoRequest request) {
        log.info("mergeTipoEquipos::REQUEST::{}", request);
        GenericResponse<Integer> response = new GenericResponse<>();

        try{
            Tipos tipoEquipo;
            tipoEquipo = tiposRepository.findById(request.getId());
            if(tipoEquipo==null){
                tipoEquipo = new Tipos();
            }
            tipoEquipo.setNombre(request.getNombre());
            tipoEquipo.setEstado(1);
            tipoEquipo=tiposRepository.save(tipoEquipo);

            response.setCode(0);
            response.setMessage("OK");
            response.setResult(tipoEquipo.getId());
        }catch (Exception e){
            response.setCode(-1);
            response.setMessage(e.getMessage());
            log.error("mergeTipoEquipos::Exception::{}",e.getMessage());
        }

        return response;
    }

    public GenericResponse<Page<Tipos>> getPrototipoList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            //crear utileria para simplificar codigo
            Pageable page = utileria.getPage(pageParams);
            Page<PrototipoModelo> responseBd = prototipoRepository.findAll(page);
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }

    public GenericResponse<Page<NegocioModel>> getNegocioList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            //crear utileria para simplificar codigo
            Pageable page = utileria.getPage(pageParams);
            Page<NegocioModel> responseBd = negocioRepository.findAll(page);
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }


    public GenericResponse<Page<CatalogResponse>> getCatalogosList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            Pageable page = utileria.getPage(pageParams);
            Page<CatalogResponse> responseBd = catalogosRepository.findAllProjectedBy(page);
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseBd);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }

    public GenericResponse<List<String>> getCatalogosAdminList() {
        GenericResponse response = new GenericResponse();
        try{
            List<String> responseService = Arrays.stream(Catalog.values()).map(Enum::name).collect(Collectors.toList());
            response.setCode(0);
            response.setMessage("OK");
            response.setResult(responseService);
        }catch (Exception exc){
            response.setCode(-1);
            response.setMessage(exc.getMessage());
        }
        return response;
    }
}


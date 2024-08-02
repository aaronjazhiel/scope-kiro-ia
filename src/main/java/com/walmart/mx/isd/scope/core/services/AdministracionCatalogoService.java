package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.CatalogoRequest;
import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.repositories.TiposRepository;
import com.walmart.mx.isd.scope.core.response.AdministracionResponse;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class AdministracionCatalogoService {

    private final TiposRepository tiposRepository;

    public AdministracionCatalogoService(TiposRepository tiposRepository) {
        this.tiposRepository = tiposRepository;
    }

    public GenericResponse<Page<Tipos>> getTiposList(PageParams pageParams) {
        GenericResponse response = new GenericResponse();
        try{
            //crear utileria para simplificar codigo

            Integer pageNumber = (pageParams.getPageNumber()!=null)?pageParams.getPageNumber():0;
            Integer pageSize = (pageParams.getPageSize()!=null)?pageParams.getPageSize():20;
            pageParams.setPageNumber(pageNumber);
            pageParams.setPageSize(pageSize);
            Pageable page = PageRequest.of(pageNumber, pageSize);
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
}

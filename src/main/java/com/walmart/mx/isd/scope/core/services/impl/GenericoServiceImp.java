package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.TiposSortColumn;
import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScopeProjection;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;
import com.walmart.mx.isd.scope.core.repositories.CatalogosAdministracionRepository;
import com.walmart.mx.isd.scope.core.repositories.ViewTiposPrototiposRepository;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.response.ResponseFileAdmin;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;


@Service
@Slf4j
public class GenericoServiceImp implements GenericoService {

    @Autowired
    ViewTiposPrototiposRepository viewTiposPrototiposRepository;

    private  final  Utileria utileria;
    private  final CatalogosAdministracionRepository catalogosAdministracionRepository;

    public GenericoServiceImp(Utileria utileria, CatalogosAdministracionRepository catalogosAdministracionRepository) {
        this.utileria = utileria;
        this.catalogosAdministracionRepository = catalogosAdministracionRepository;
    }

    public Page<ViewTipoPrototipoModel> getTipos(Integer idPrototipo,PageParams pageParams) {

        Integer pageNumber = (pageParams.getPageNumber()!=null)?pageParams.getPageNumber():0;
        Integer pageSize = (pageParams.getPageSize()!=null)?pageParams.getPageSize():20;
        Sort.Direction direction =Sort.Direction.DESC;

        String sort ="idTipo";
        TiposSortColumn sortColumn = TiposSortColumn.fromSortColumn(sort);

        Pageable page = PageRequest.of(pageNumber, pageSize, Sort.by(direction, sortColumn.getDbColumn()));
        Page<ViewTipoPrototipoModel> responseBd = viewTiposPrototiposRepository.findByIdPrototipo(idPrototipo,page);
        log.info("ResponseBd:{}",responseBd);
        return responseBd ;
    }

    @Override
    public byte[]    exportScope(Integer idLayout)  {
        List<ScCatalogosAdministracionModel> model = catalogosAdministracionRepository.findAllByIdPrototipo(3L);
        byte[] response = new byte[0];
        try {
            response = utileria.generateScope(model);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return response;

    }

}

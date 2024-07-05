package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.TiposSortColumn;
import com.walmart.mx.isd.scope.core.model.Tipos;
import com.walmart.mx.isd.scope.core.repositories.TiposRepository;
import com.walmart.mx.isd.scope.core.services.GenericoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class GenericoServiceImp implements GenericoService {

    @Autowired
    TiposRepository tiposRepository;

    public Page<Tipos> getTipos(PageParams pageParams) {

        Integer pageNumber = (pageParams.getPageNumber()!=null)?pageParams.getPageNumber():0;
        Integer pageSize = (pageParams.getPageSize()!=null)?pageParams.getPageSize():20;
        Sort.Direction direction = (pageParams.getSortDir()!=null)? pageParams.getSortDir():Sort.Direction.ASC;

        String sort = (pageParams.getSort()!=null)?pageParams.getSort():"id";
        TiposSortColumn sortColumn = TiposSortColumn.fromSortColumn(sort);

        Pageable page = PageRequest.of(pageNumber, pageSize, Sort.by(direction, sortColumn.getDbColumn()));
        Page<Tipos> responseBd = tiposRepository.findAll(page);
        log.info("ResponseBd:{}",responseBd);
        return responseBd ;
    }

}

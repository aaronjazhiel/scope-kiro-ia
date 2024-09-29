package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.dto.ScopeResponse;
import com.walmart.mx.isd.scope.core.model.ViewTipoPrototipoModel;

import org.springframework.data.domain.Page;

public interface GenericoService {
    Page<ViewTipoPrototipoModel> getTipos(Integer id,PageParams pageParams);
    ScopeResponse exportScope(Integer idLayout);
}
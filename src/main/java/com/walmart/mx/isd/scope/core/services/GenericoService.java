package com.walmart.mx.isd.scope.core.services;

import com.walmart.mx.isd.scope.core.dto.PageParams;
import com.walmart.mx.isd.scope.core.model.Tipos;
import org.springframework.data.domain.Page;

public interface GenericoService {
	 Page<Tipos> getTipos(PageParams pageParams);
}